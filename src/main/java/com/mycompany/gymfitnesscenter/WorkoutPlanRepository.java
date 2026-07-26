package com.mycompany.gymfitnesscenter;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Process-local workout-plan storage used by the trainer workflow.
 */
public final class WorkoutPlanRepository {
    private static final WorkoutPlanRepository INSTANCE = new WorkoutPlanRepository();

    private final Map<Integer, String> plansByUserId = new HashMap<>();

    private WorkoutPlanRepository() {
    }

    public static WorkoutPlanRepository getInstance() {
        return INSTANCE;
    }

    public void assign(int userId, String workoutPlan) {
        if (userId <= 0) {
            throw new IllegalArgumentException("User ID must be positive.");
        }
        if (workoutPlan == null || workoutPlan.isBlank()) {
            throw new IllegalArgumentException("Workout plan cannot be blank.");
        }
        plansByUserId.put(userId, workoutPlan.trim());
    }

    public Optional<String> findByUserId(int userId) {
        return Optional.ofNullable(plansByUserId.get(userId));
    }
}
