package com.gymtracker.app.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.gymtracker.app.data.entity.ExerciseEntity;
import com.gymtracker.app.data.entity.LoggedSetEntity;
import com.gymtracker.app.data.entity.WorkoutSessionEntity;
import com.gymtracker.app.data.entity.WorkoutSplitEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class GymDao_Impl implements GymDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ExerciseEntity> __insertionAdapterOfExerciseEntity;

  private final EntityInsertionAdapter<WorkoutSplitEntity> __insertionAdapterOfWorkoutSplitEntity;

  private final EntityInsertionAdapter<WorkoutSessionEntity> __insertionAdapterOfWorkoutSessionEntity;

  private final EntityInsertionAdapter<LoggedSetEntity> __insertionAdapterOfLoggedSetEntity;

  public GymDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfExerciseEntity = new EntityInsertionAdapter<ExerciseEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `exercises` (`id`,`name`,`targetMuscle`,`splitCategory`,`equipment`,`description`,`tips`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ExerciseEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getTargetMuscle());
        statement.bindString(4, entity.getSplitCategory());
        statement.bindString(5, entity.getEquipment());
        statement.bindString(6, entity.getDescription());
        statement.bindString(7, entity.getTips());
      }
    };
    this.__insertionAdapterOfWorkoutSplitEntity = new EntityInsertionAdapter<WorkoutSplitEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `workout_splits` (`id`,`splitType`,`daysCount`,`activeDayIndex`,`routineDaysJson`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final WorkoutSplitEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getSplitType());
        statement.bindLong(3, entity.getDaysCount());
        statement.bindLong(4, entity.getActiveDayIndex());
        statement.bindString(5, entity.getRoutineDaysJson());
      }
    };
    this.__insertionAdapterOfWorkoutSessionEntity = new EntityInsertionAdapter<WorkoutSessionEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `workout_sessions` (`id`,`dateIso`,`dayName`,`splitType`,`startTimeMillis`,`endTimeMillis`,`totalVolumeKg`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final WorkoutSessionEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getDateIso());
        statement.bindString(3, entity.getDayName());
        statement.bindString(4, entity.getSplitType());
        statement.bindLong(5, entity.getStartTimeMillis());
        statement.bindLong(6, entity.getEndTimeMillis());
        statement.bindDouble(7, entity.getTotalVolumeKg());
        statement.bindString(8, entity.getNotes());
      }
    };
    this.__insertionAdapterOfLoggedSetEntity = new EntityInsertionAdapter<LoggedSetEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `logged_sets` (`id`,`sessionId`,`exerciseId`,`setNumber`,`weightKg`,`reps`,`rpe`,`isWarmup`,`isCompleted`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LoggedSetEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getSessionId());
        statement.bindLong(3, entity.getExerciseId());
        statement.bindLong(4, entity.getSetNumber());
        statement.bindDouble(5, entity.getWeightKg());
        statement.bindLong(6, entity.getReps());
        statement.bindDouble(7, entity.getRpe());
        final int _tmp = entity.isWarmup() ? 1 : 0;
        statement.bindLong(8, _tmp);
        final int _tmp_1 = entity.isCompleted() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
      }
    };
  }

  @Override
  public Object insertExercises(final List<ExerciseEntity> exercises,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfExerciseEntity.insert(exercises);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object setWorkoutSplit(final WorkoutSplitEntity split,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfWorkoutSplitEntity.insert(split);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertSession(final WorkoutSessionEntity session,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfWorkoutSessionEntity.insertAndReturnId(session);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertSets(final List<LoggedSetEntity> sets,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfLoggedSetEntity.insert(sets);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ExerciseEntity>> getAllExercises() {
    final String _sql = "SELECT * FROM exercises ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"exercises"}, new Callable<List<ExerciseEntity>>() {
      @Override
      @NonNull
      public List<ExerciseEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfTargetMuscle = CursorUtil.getColumnIndexOrThrow(_cursor, "targetMuscle");
          final int _cursorIndexOfSplitCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "splitCategory");
          final int _cursorIndexOfEquipment = CursorUtil.getColumnIndexOrThrow(_cursor, "equipment");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTips = CursorUtil.getColumnIndexOrThrow(_cursor, "tips");
          final List<ExerciseEntity> _result = new ArrayList<ExerciseEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExerciseEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpTargetMuscle;
            _tmpTargetMuscle = _cursor.getString(_cursorIndexOfTargetMuscle);
            final String _tmpSplitCategory;
            _tmpSplitCategory = _cursor.getString(_cursorIndexOfSplitCategory);
            final String _tmpEquipment;
            _tmpEquipment = _cursor.getString(_cursorIndexOfEquipment);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpTips;
            _tmpTips = _cursor.getString(_cursorIndexOfTips);
            _item = new ExerciseEntity(_tmpId,_tmpName,_tmpTargetMuscle,_tmpSplitCategory,_tmpEquipment,_tmpDescription,_tmpTips);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ExerciseEntity>> getExercisesForCategory(final String category,
      final String targetMuscle) {
    final String _sql = "SELECT * FROM exercises WHERE splitCategory = ? OR targetMuscle = ? ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, category);
    _argIndex = 2;
    _statement.bindString(_argIndex, targetMuscle);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"exercises"}, new Callable<List<ExerciseEntity>>() {
      @Override
      @NonNull
      public List<ExerciseEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfTargetMuscle = CursorUtil.getColumnIndexOrThrow(_cursor, "targetMuscle");
          final int _cursorIndexOfSplitCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "splitCategory");
          final int _cursorIndexOfEquipment = CursorUtil.getColumnIndexOrThrow(_cursor, "equipment");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTips = CursorUtil.getColumnIndexOrThrow(_cursor, "tips");
          final List<ExerciseEntity> _result = new ArrayList<ExerciseEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExerciseEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpTargetMuscle;
            _tmpTargetMuscle = _cursor.getString(_cursorIndexOfTargetMuscle);
            final String _tmpSplitCategory;
            _tmpSplitCategory = _cursor.getString(_cursorIndexOfSplitCategory);
            final String _tmpEquipment;
            _tmpEquipment = _cursor.getString(_cursorIndexOfEquipment);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpTips;
            _tmpTips = _cursor.getString(_cursorIndexOfTips);
            _item = new ExerciseEntity(_tmpId,_tmpName,_tmpTargetMuscle,_tmpSplitCategory,_tmpEquipment,_tmpDescription,_tmpTips);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getExerciseCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM exercises";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<WorkoutSplitEntity> getActiveSplit() {
    final String _sql = "SELECT * FROM workout_splits LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"workout_splits"}, new Callable<WorkoutSplitEntity>() {
      @Override
      @Nullable
      public WorkoutSplitEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSplitType = CursorUtil.getColumnIndexOrThrow(_cursor, "splitType");
          final int _cursorIndexOfDaysCount = CursorUtil.getColumnIndexOrThrow(_cursor, "daysCount");
          final int _cursorIndexOfActiveDayIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "activeDayIndex");
          final int _cursorIndexOfRoutineDaysJson = CursorUtil.getColumnIndexOrThrow(_cursor, "routineDaysJson");
          final WorkoutSplitEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSplitType;
            _tmpSplitType = _cursor.getString(_cursorIndexOfSplitType);
            final int _tmpDaysCount;
            _tmpDaysCount = _cursor.getInt(_cursorIndexOfDaysCount);
            final int _tmpActiveDayIndex;
            _tmpActiveDayIndex = _cursor.getInt(_cursorIndexOfActiveDayIndex);
            final String _tmpRoutineDaysJson;
            _tmpRoutineDaysJson = _cursor.getString(_cursorIndexOfRoutineDaysJson);
            _result = new WorkoutSplitEntity(_tmpId,_tmpSplitType,_tmpDaysCount,_tmpActiveDayIndex,_tmpRoutineDaysJson);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<WorkoutSessionEntity>> getAllSessions() {
    final String _sql = "SELECT * FROM workout_sessions ORDER BY dateIso DESC, id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"workout_sessions"}, new Callable<List<WorkoutSessionEntity>>() {
      @Override
      @NonNull
      public List<WorkoutSessionEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDateIso = CursorUtil.getColumnIndexOrThrow(_cursor, "dateIso");
          final int _cursorIndexOfDayName = CursorUtil.getColumnIndexOrThrow(_cursor, "dayName");
          final int _cursorIndexOfSplitType = CursorUtil.getColumnIndexOrThrow(_cursor, "splitType");
          final int _cursorIndexOfStartTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "startTimeMillis");
          final int _cursorIndexOfEndTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "endTimeMillis");
          final int _cursorIndexOfTotalVolumeKg = CursorUtil.getColumnIndexOrThrow(_cursor, "totalVolumeKg");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<WorkoutSessionEntity> _result = new ArrayList<WorkoutSessionEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WorkoutSessionEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpDateIso;
            _tmpDateIso = _cursor.getString(_cursorIndexOfDateIso);
            final String _tmpDayName;
            _tmpDayName = _cursor.getString(_cursorIndexOfDayName);
            final String _tmpSplitType;
            _tmpSplitType = _cursor.getString(_cursorIndexOfSplitType);
            final long _tmpStartTimeMillis;
            _tmpStartTimeMillis = _cursor.getLong(_cursorIndexOfStartTimeMillis);
            final long _tmpEndTimeMillis;
            _tmpEndTimeMillis = _cursor.getLong(_cursorIndexOfEndTimeMillis);
            final double _tmpTotalVolumeKg;
            _tmpTotalVolumeKg = _cursor.getDouble(_cursorIndexOfTotalVolumeKg);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new WorkoutSessionEntity(_tmpId,_tmpDateIso,_tmpDayName,_tmpSplitType,_tmpStartTimeMillis,_tmpEndTimeMillis,_tmpTotalVolumeKg,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getSessionForDate(final String dateIso,
      final Continuation<? super WorkoutSessionEntity> $completion) {
    final String _sql = "SELECT * FROM workout_sessions WHERE dateIso = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, dateIso);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<WorkoutSessionEntity>() {
      @Override
      @Nullable
      public WorkoutSessionEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDateIso = CursorUtil.getColumnIndexOrThrow(_cursor, "dateIso");
          final int _cursorIndexOfDayName = CursorUtil.getColumnIndexOrThrow(_cursor, "dayName");
          final int _cursorIndexOfSplitType = CursorUtil.getColumnIndexOrThrow(_cursor, "splitType");
          final int _cursorIndexOfStartTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "startTimeMillis");
          final int _cursorIndexOfEndTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "endTimeMillis");
          final int _cursorIndexOfTotalVolumeKg = CursorUtil.getColumnIndexOrThrow(_cursor, "totalVolumeKg");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final WorkoutSessionEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpDateIso;
            _tmpDateIso = _cursor.getString(_cursorIndexOfDateIso);
            final String _tmpDayName;
            _tmpDayName = _cursor.getString(_cursorIndexOfDayName);
            final String _tmpSplitType;
            _tmpSplitType = _cursor.getString(_cursorIndexOfSplitType);
            final long _tmpStartTimeMillis;
            _tmpStartTimeMillis = _cursor.getLong(_cursorIndexOfStartTimeMillis);
            final long _tmpEndTimeMillis;
            _tmpEndTimeMillis = _cursor.getLong(_cursorIndexOfEndTimeMillis);
            final double _tmpTotalVolumeKg;
            _tmpTotalVolumeKg = _cursor.getDouble(_cursorIndexOfTotalVolumeKg);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new WorkoutSessionEntity(_tmpId,_tmpDateIso,_tmpDayName,_tmpSplitType,_tmpStartTimeMillis,_tmpEndTimeMillis,_tmpTotalVolumeKg,_tmpNotes);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<WorkoutSessionEntity>> getSessionsForMonth(final String yearMonth) {
    final String _sql = "SELECT * FROM workout_sessions WHERE dateIso LIKE ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, yearMonth);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"workout_sessions"}, new Callable<List<WorkoutSessionEntity>>() {
      @Override
      @NonNull
      public List<WorkoutSessionEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfDateIso = CursorUtil.getColumnIndexOrThrow(_cursor, "dateIso");
          final int _cursorIndexOfDayName = CursorUtil.getColumnIndexOrThrow(_cursor, "dayName");
          final int _cursorIndexOfSplitType = CursorUtil.getColumnIndexOrThrow(_cursor, "splitType");
          final int _cursorIndexOfStartTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "startTimeMillis");
          final int _cursorIndexOfEndTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "endTimeMillis");
          final int _cursorIndexOfTotalVolumeKg = CursorUtil.getColumnIndexOrThrow(_cursor, "totalVolumeKg");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<WorkoutSessionEntity> _result = new ArrayList<WorkoutSessionEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WorkoutSessionEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpDateIso;
            _tmpDateIso = _cursor.getString(_cursorIndexOfDateIso);
            final String _tmpDayName;
            _tmpDayName = _cursor.getString(_cursorIndexOfDayName);
            final String _tmpSplitType;
            _tmpSplitType = _cursor.getString(_cursorIndexOfSplitType);
            final long _tmpStartTimeMillis;
            _tmpStartTimeMillis = _cursor.getLong(_cursorIndexOfStartTimeMillis);
            final long _tmpEndTimeMillis;
            _tmpEndTimeMillis = _cursor.getLong(_cursorIndexOfEndTimeMillis);
            final double _tmpTotalVolumeKg;
            _tmpTotalVolumeKg = _cursor.getDouble(_cursorIndexOfTotalVolumeKg);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new WorkoutSessionEntity(_tmpId,_tmpDateIso,_tmpDayName,_tmpSplitType,_tmpStartTimeMillis,_tmpEndTimeMillis,_tmpTotalVolumeKg,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getSetsForSession(final long sessionId,
      final Continuation<? super List<LoggedSetEntity>> $completion) {
    final String _sql = "SELECT * FROM logged_sets WHERE sessionId = ? ORDER BY exerciseId ASC, setNumber ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, sessionId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<LoggedSetEntity>>() {
      @Override
      @NonNull
      public List<LoggedSetEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionId");
          final int _cursorIndexOfExerciseId = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseId");
          final int _cursorIndexOfSetNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "setNumber");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weightKg");
          final int _cursorIndexOfReps = CursorUtil.getColumnIndexOrThrow(_cursor, "reps");
          final int _cursorIndexOfRpe = CursorUtil.getColumnIndexOrThrow(_cursor, "rpe");
          final int _cursorIndexOfIsWarmup = CursorUtil.getColumnIndexOrThrow(_cursor, "isWarmup");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final List<LoggedSetEntity> _result = new ArrayList<LoggedSetEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LoggedSetEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpSessionId;
            _tmpSessionId = _cursor.getLong(_cursorIndexOfSessionId);
            final long _tmpExerciseId;
            _tmpExerciseId = _cursor.getLong(_cursorIndexOfExerciseId);
            final int _tmpSetNumber;
            _tmpSetNumber = _cursor.getInt(_cursorIndexOfSetNumber);
            final double _tmpWeightKg;
            _tmpWeightKg = _cursor.getDouble(_cursorIndexOfWeightKg);
            final int _tmpReps;
            _tmpReps = _cursor.getInt(_cursorIndexOfReps);
            final double _tmpRpe;
            _tmpRpe = _cursor.getDouble(_cursorIndexOfRpe);
            final boolean _tmpIsWarmup;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsWarmup);
            _tmpIsWarmup = _tmp != 0;
            final boolean _tmpIsCompleted;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_1 != 0;
            _item = new LoggedSetEntity(_tmpId,_tmpSessionId,_tmpExerciseId,_tmpSetNumber,_tmpWeightKg,_tmpReps,_tmpRpe,_tmpIsWarmup,_tmpIsCompleted);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<LoggedSetEntity>> getSetsForExercise(final long exerciseId) {
    final String _sql = "\n"
            + "        SELECT ls.* FROM logged_sets ls \n"
            + "        INNER JOIN workout_sessions ws ON ls.sessionId = ws.id \n"
            + "        WHERE ls.exerciseId = ? \n"
            + "        ORDER BY ws.dateIso DESC, ls.setNumber ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, exerciseId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"logged_sets",
        "workout_sessions"}, new Callable<List<LoggedSetEntity>>() {
      @Override
      @NonNull
      public List<LoggedSetEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSessionId = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionId");
          final int _cursorIndexOfExerciseId = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseId");
          final int _cursorIndexOfSetNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "setNumber");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weightKg");
          final int _cursorIndexOfReps = CursorUtil.getColumnIndexOrThrow(_cursor, "reps");
          final int _cursorIndexOfRpe = CursorUtil.getColumnIndexOrThrow(_cursor, "rpe");
          final int _cursorIndexOfIsWarmup = CursorUtil.getColumnIndexOrThrow(_cursor, "isWarmup");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final List<LoggedSetEntity> _result = new ArrayList<LoggedSetEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LoggedSetEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpSessionId;
            _tmpSessionId = _cursor.getLong(_cursorIndexOfSessionId);
            final long _tmpExerciseId;
            _tmpExerciseId = _cursor.getLong(_cursorIndexOfExerciseId);
            final int _tmpSetNumber;
            _tmpSetNumber = _cursor.getInt(_cursorIndexOfSetNumber);
            final double _tmpWeightKg;
            _tmpWeightKg = _cursor.getDouble(_cursorIndexOfWeightKg);
            final int _tmpReps;
            _tmpReps = _cursor.getInt(_cursorIndexOfReps);
            final double _tmpRpe;
            _tmpRpe = _cursor.getDouble(_cursorIndexOfRpe);
            final boolean _tmpIsWarmup;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsWarmup);
            _tmpIsWarmup = _tmp != 0;
            final boolean _tmpIsCompleted;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_1 != 0;
            _item = new LoggedSetEntity(_tmpId,_tmpSessionId,_tmpExerciseId,_tmpSetNumber,_tmpWeightKg,_tmpReps,_tmpRpe,_tmpIsWarmup,_tmpIsCompleted);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ExerciseHistoryPoint>> getExerciseHistoryRaw(final long exerciseId) {
    final String _sql = "\n"
            + "        SELECT ws.dateIso, ls.weightKg, ls.reps, ls.rpe \n"
            + "        FROM logged_sets ls \n"
            + "        INNER JOIN workout_sessions ws ON ls.sessionId = ws.id \n"
            + "        WHERE ls.exerciseId = ? \n"
            + "        ORDER BY ws.dateIso ASC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, exerciseId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"logged_sets",
        "workout_sessions"}, new Callable<List<ExerciseHistoryPoint>>() {
      @Override
      @NonNull
      public List<ExerciseHistoryPoint> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDateIso = 0;
          final int _cursorIndexOfWeightKg = 1;
          final int _cursorIndexOfReps = 2;
          final int _cursorIndexOfRpe = 3;
          final List<ExerciseHistoryPoint> _result = new ArrayList<ExerciseHistoryPoint>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExerciseHistoryPoint _item;
            final String _tmpDateIso;
            _tmpDateIso = _cursor.getString(_cursorIndexOfDateIso);
            final double _tmpWeightKg;
            _tmpWeightKg = _cursor.getDouble(_cursorIndexOfWeightKg);
            final int _tmpReps;
            _tmpReps = _cursor.getInt(_cursorIndexOfReps);
            final double _tmpRpe;
            _tmpRpe = _cursor.getDouble(_cursorIndexOfRpe);
            _item = new ExerciseHistoryPoint(_tmpDateIso,_tmpWeightKg,_tmpReps,_tmpRpe);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
