// Workout.java
import java.util.Date;

enum WorkoutType { }
enum WorkoutStatus { }
enum WorkoutMetrics { }

class Scheduler { }

public class Workout {
    private String id;
    private Date date;
    private String title;
    private WorkoutType workoutType;
    private WorkoutStatus status;
    private String notes;
    private Scheduler scheduledBy;

    public void complete(WorkoutMetrics metrics) {
    }

    public void reschedule(Date newDate) {
    }

    public int estimateCaloriesUsed() {
        return 0;
    }
}