import java.util.List;

enum WorkoutRecord { } // Placeholder enum
enum DateInterval { } // Placeholder enum

public class ProgressTracker {
    private String userid;
    private int streak;
    private int bestStreak;
    private List<WorkoutRecord> workoutHistory;
    private WorkoutRecord recentWorkoutResults;
    private double getAchievementPeriod;
    private double updateIMAXIncreased;

    public double getAchievement(DateInterval period) {
        // Stub method
        return 0.0;
    }

    public double updateIMAX(String increased) {
        // Stub method
        return 0.0;
    }
}