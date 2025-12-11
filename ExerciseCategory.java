import java.util.List;
import java.util.Set;

enum Goal { }
enum Level { }
enum Equipment { }
enum WorkoutSlot { }
enum History { }

class Exercise { }
class UserProfile { }

public class ExerciseCategory {
    private List<Exercise> exercises;
    private String categoryName;

    public List<Exercise> filterByGoal(Goal goal, Set<Equipment> equipment, Level level) {
        return null;
    }

    public List<Exercise> recommendForSlot(WorkoutSlot slot, UserProfile user, History history) {
        return null;
    }
}