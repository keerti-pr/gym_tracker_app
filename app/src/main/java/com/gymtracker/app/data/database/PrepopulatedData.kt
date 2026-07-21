package com.gymtracker.app.data.database

import com.gymtracker.app.data.entity.ExerciseEntity

object PrepopulatedData {
    val INITIAL_EXERCISES = listOf(
        // PUSH / CHEST / SHOULDERS / TRICEPS
        ExerciseEntity(
            name = "Barbell Bench Press",
            targetMuscle = "Chest",
            splitCategory = "Push",
            equipment = "Barbell",
            description = "Primary chest compound exercise targeting middle and lower pectorals.",
            tips = "Keep shoulder blades retracted, arch lower back slightly, squeeze chest at top."
        ),
        ExerciseEntity(
            name = "Incline Dumbbell Press",
            targetMuscle = "Chest",
            splitCategory = "Push",
            equipment = "Dumbbell",
            description = "Targets upper chest fibers (clavicular head).",
            tips = "Set bench at 30 degrees angle, lower weights smoothly to mid-chest level."
        ),
        ExerciseEntity(
            name = "Overhead Barbell Press (OHP)",
            targetMuscle = "Shoulders",
            splitCategory = "Push",
            equipment = "Barbell",
            description = "Heavy compound overhead press for anterior and lateral deltoids.",
            tips = "Brace core tight, push bar vertically right past your face."
        ),
        ExerciseEntity(
            name = "Dumbbell Lateral Raise",
            targetMuscle = "Shoulders",
            splitCategory = "Push",
            equipment = "Dumbbell",
            description = "Isolation exercise for building wide side delts.",
            tips = "Lead with elbows, keep pinkies slightly raised, avoid momentum."
        ),
        ExerciseEntity(
            name = "Triceps Rope Pushdown",
            targetMuscle = "Triceps",
            splitCategory = "Push",
            equipment = "Cable",
            description = "Isolates lateral and medial heads of the triceps.",
            tips = "Keep elbows locked to your sides and flare rope ends out at full extension."
        ),
        ExerciseEntity(
            name = "Skull Crushers (EZ Bar)",
            targetMuscle = "Triceps",
            splitCategory = "Push",
            equipment = "Barbell",
            description = "Targets long head of triceps for arm thickness.",
            tips = "Lower bar towards forehead/behind head with elbows pointed straight up."
        ),

        // PULL / BACK / BICEPS
        ExerciseEntity(
            name = "Barbell Deadlift",
            targetMuscle = "Back",
            splitCategory = "Pull",
            equipment = "Barbell",
            description = "Ultimate full posterior chain & lower back builder.",
            tips = "Keep spine neutral, pull slack out of the bar, drive through heels."
        ),
        ExerciseEntity(
            name = "Lat Pulldown / Pull-ups",
            targetMuscle = "Back",
            splitCategory = "Pull",
            equipment = "Cable",
            description = "Develops latissimus dorsi width and upper back strength.",
            tips = "Pull bar to upper chest, drive elbows down into your hips."
        ),
        ExerciseEntity(
            name = "Bent Over Barbell Row",
            targetMuscle = "Back",
            splitCategory = "Pull",
            equipment = "Barbell",
            description = "Compound row targeting mid-back thickness and lats.",
            tips = "Hinge at hips to 45 degrees, pull bar towards belly button."
        ),
        ExerciseEntity(
            name = "Face Pulls",
            targetMuscle = "Shoulders",
            splitCategory = "Pull",
            equipment = "Cable",
            description = "Critical for rear delts and shoulder health/posture.",
            tips = "Pull rope toward nose level, rotate hands back into high double-bicep pose."
        ),
        ExerciseEntity(
            name = "Barbell Bicep Curl",
            targetMuscle = "Biceps",
            splitCategory = "Pull",
            equipment = "Barbell",
            description = "Classic bicep mass builder.",
            tips = "Keep upper arms static, contract biceps hard at top of movement."
        ),
        ExerciseEntity(
            name = "Hammer Curls",
            targetMuscle = "Biceps",
            splitCategory = "Pull",
            equipment = "Dumbbell",
            description = "Targets brachialis & brachioradialis for forearm & arm thickness.",
            tips = "Neutral grip (palms facing inward throughout)."
        ),

        // LEGS / QUADS / HAMSTRINGS / CALVES
        ExerciseEntity(
            name = "Barbell Back Squat",
            targetMuscle = "Quads",
            splitCategory = "Legs",
            equipment = "Barbell",
            description = "King of leg exercises targeting quads, glutes, and core.",
            tips = "Squat to parallel or lower, keep chest upright, knees tracking over toes."
        ),
        ExerciseEntity(
            name = "Romanian Deadlift (RDL)",
            targetMuscle = "Hamstrings",
            splitCategory = "Legs",
            equipment = "Barbell",
            description = "Focuses on hamstring stretch and glute hypertrophy.",
            tips = "Push hips back, lower bar along shins until hamstrings feel fully stretched."
        ),
        ExerciseEntity(
            name = "Leg Press",
            targetMuscle = "Quads",
            splitCategory = "Legs",
            equipment = "Machine",
            description = "Machine leg builder allowing heavy quad loading with lower back support.",
            tips = "Avoid locking knees forcefully at top; maintain smooth motion."
        ),
        ExerciseEntity(
            name = "Lying Leg Curl",
            targetMuscle = "Hamstrings",
            splitCategory = "Legs",
            equipment = "Machine",
            description = "Direct knee flexion exercise for hamstring development.",
            tips = "Keep hips flat against pad, pause for 1 sec at peak contraction."
        ),
        ExerciseEntity(
            name = "Standing Calf Raise",
            targetMuscle = "Calves",
            splitCategory = "Legs",
            equipment = "Machine",
            description = "Targets gastrocnemius calf muscle.",
            tips = "Pause at bottom stretch for 2 seconds to eliminate Achilles tendon bounce."
        ),
        ExerciseEntity(
            name = "Hanging Leg Raise",
            targetMuscle = "Abs",
            splitCategory = "Legs",
            equipment = "Bodyweight",
            description = "Core and lower ab builder.",
            tips = "Curl pelvis upward, control lowering phase without swinging."
        )
    )
}
