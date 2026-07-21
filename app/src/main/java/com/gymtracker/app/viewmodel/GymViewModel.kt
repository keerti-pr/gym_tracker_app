package com.gymtracker.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.gymtracker.app.data.dao.ExerciseHistoryPoint
import com.gymtracker.app.data.entity.*
import com.gymtracker.app.data.model.SessionDetail
import com.gymtracker.app.data.repository.GymRepository
import com.gymtracker.app.domain.OverloadEngine
import com.gymtracker.app.domain.OverloadRecommendation
import com.gymtracker.app.domain.RecommendationEngine
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class ActiveWorkoutState(
    val selectedDayName: String = "Push Day A",
    val selectedExercises: List<Pair<ExerciseEntity, List<LoggedSetEntity>>> = emptyList(),
    val notes: String = "",
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false
)

class GymViewModel(private val repository: GymRepository) : ViewModel() {

    val activeSplit: StateFlow<WorkoutSplitEntity?> = repository.activeSplit.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), null
    )

    val allExercises: StateFlow<List<ExerciseEntity>> = repository.allExercises.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    val allSessions: StateFlow<List<WorkoutSessionEntity>> = repository.allSessions.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    // Current selected date for calendar view (default today: YYYY-MM-DD)
    private val _selectedCalendarDate = MutableStateFlow(LocalDate.now().format(DateTimeFormatter.ISO_DATE))
    val selectedCalendarDate: StateFlow<String> = _selectedCalendarDate.asStateFlow()

    private val _selectedSessionDetail = MutableStateFlow<SessionDetail?>(null)
    val selectedSessionDetail: StateFlow<SessionDetail?> = _selectedSessionDetail.asStateFlow()

    // Active workout logger state
    private val _workoutState = MutableStateFlow(ActiveWorkoutState())
    val workoutState: StateFlow<ActiveWorkoutState> = _workoutState.asStateFlow()

    // Exercise Analytics state
    private val _selectedExerciseForAnalytics = MutableStateFlow<ExerciseEntity?>(null)
    val selectedExerciseForAnalytics: StateFlow<ExerciseEntity?> = _selectedExerciseForAnalytics.asStateFlow()

    private val _exerciseHistoryPoints = MutableStateFlow<List<ExerciseHistoryPoint>>(emptyList())
    val exerciseHistoryPoints: StateFlow<List<ExerciseHistoryPoint>> = _exerciseHistoryPoints.asStateFlow()

    private val _overloadRecommendation = MutableStateFlow<OverloadRecommendation?>(null)
    val overloadRecommendation: StateFlow<OverloadRecommendation?> = _overloadRecommendation.asStateFlow()

    init {
        // Automatically select the first exercise for analytics when exercises load
        viewModelScope.launch {
            allExercises.collect { list ->
                if (list.isNotEmpty() && _selectedExerciseForAnalytics.value == null) {
                    selectExerciseForAnalytics(list.first())
                }
            }
        }
    }

    fun selectCalendarDate(dateIso: String) {
        _selectedCalendarDate.value = dateIso
        viewModelScope.launch {
            val detail = repository.getSessionDetailForDate(dateIso)
            _selectedSessionDetail.value = detail
        }
    }

    fun updateSplit(splitType: String, daysCount: Int, routineDays: List<String>) {
        viewModelScope.launch {
            repository.updateWorkoutSplit(splitType, daysCount, routineDays)
        }
    }

    fun startWorkoutSession(dayName: String) {
        val currentSplit = activeSplit.value?.splitType ?: "PPL"
        val recommended = RecommendationEngine.getRecommendedExercisesForDay(dayName, allExercises.value)
        val initialPairs = recommended.take(5).map { exercise ->
            val defaultSets = listOf(
                LoggedSetEntity(sessionId = 0, exerciseId = exercise.id, setNumber = 1, weightKg = 60.0, reps = 10),
                LoggedSetEntity(sessionId = 0, exerciseId = exercise.id, setNumber = 2, weightKg = 60.0, reps = 10),
                LoggedSetEntity(sessionId = 0, exerciseId = exercise.id, setNumber = 3, weightKg = 60.0, reps = 8)
            )
            Pair(exercise, defaultSets)
        }
        _workoutState.value = ActiveWorkoutState(
            selectedDayName = dayName,
            selectedExercises = initialPairs
        )
    }

    fun addExerciseToWorkout(exercise: ExerciseEntity) {
        val current = _workoutState.value.selectedExercises.toMutableList()
        if (current.none { it.first.id == exercise.id }) {
            val defaultSets = listOf(
                LoggedSetEntity(sessionId = 0, exerciseId = exercise.id, setNumber = 1, weightKg = 40.0, reps = 10)
            )
            current.add(Pair(exercise, defaultSets))
            _workoutState.value = _workoutState.value.copy(selectedExercises = current)
        }
    }

    fun addSetToExercise(exerciseId: Long) {
        val current = _workoutState.value.selectedExercises.map { (ex, sets) ->
            if (ex.id == exerciseId) {
                val lastSet = sets.lastOrNull()
                val nextSet = LoggedSetEntity(
                    sessionId = 0,
                    exerciseId = exerciseId,
                    setNumber = sets.size + 1,
                    weightKg = lastSet?.weightKg ?: 40.0,
                    reps = lastSet?.reps ?: 10
                )
                Pair(ex, sets + nextSet)
            } else Pair(ex, sets)
        }
        _workoutState.value = _workoutState.value.copy(selectedExercises = current)
    }

    fun updateSetData(exerciseId: Long, setIndex: Int, weightKg: Double, reps: Int, isCompleted: Boolean) {
        val current = _workoutState.value.selectedExercises.map { (ex, sets) ->
            if (ex.id == exerciseId) {
                val updatedSets = sets.mapIndexed { idx, set ->
                    if (idx == setIndex) {
                        set.copy(weightKg = weightKg, reps = reps, isCompleted = isCompleted)
                    } else set
                }
                Pair(ex, updatedSets)
            } else Pair(ex, sets)
        }
        _workoutState.value = _workoutState.value.copy(selectedExercises = current)
    }

    fun removeSet(exerciseId: Long, setIndex: Int) {
        val current = _workoutState.value.selectedExercises.map { (ex, sets) ->
            if (ex.id == exerciseId) {
                val updatedSets = sets.filterIndexed { idx, _ -> idx != setIndex }
                Pair(ex, updatedSets)
            } else Pair(ex, sets)
        }
        _workoutState.value = _workoutState.value.copy(selectedExercises = current)
    }

    fun saveWorkoutSession() {
        val state = _workoutState.value
        if (state.selectedExercises.isEmpty()) return
        viewModelScope.launch {
            _workoutState.value = state.copy(isSaving = true)
            val todayIso = LocalDate.now().format(DateTimeFormatter.ISO_DATE)
            val splitType = activeSplit.value?.splitType ?: "PPL"
            repository.saveWorkoutSession(
                dateIso = todayIso,
                dayName = state.selectedDayName,
                splitType = splitType,
                exerciseSetPairs = state.selectedExercises,
                notes = state.notes
            )
            _workoutState.value = state.copy(isSaving = false, saveSuccess = true)
            selectCalendarDate(todayIso)
        }
    }

    fun selectExerciseForAnalytics(exercise: ExerciseEntity) {
        _selectedExerciseForAnalytics.value = exercise
        viewModelScope.launch {
            repository.getExerciseHistory(exercise.id).collect { history ->
                _exerciseHistoryPoints.value = history
                _overloadRecommendation.value = OverloadEngine.generateRecommendation(history)
            }
        }
    }

    fun addCustomExercise(name: String, targetMuscle: String, splitCategory: String, equipment: String) {
        viewModelScope.launch {
            val entity = ExerciseEntity(
                name = name,
                targetMuscle = targetMuscle,
                splitCategory = splitCategory,
                equipment = equipment
            )
            repository.insertCustomExercise(entity)
        }
    }
}

class ViewModelFactory(private val repository: GymRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GymViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return GymViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
