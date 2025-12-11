import java.net.URL;
import java.util.Set;

enum MuscleGroup { }
enum ExerciseType { }
enum Level { }
enum Equipment { }

public class Exercise {
    private String id;
    private Set<MuscleGroup> muscleGroups;
    private ExerciseType type;
    private Level difficultyLevel;
    private URL videoUrl;
    private String description;
    private int defaultReps;
    private Equipment goldStandardEquipment;

    public Exercise getAlternative(Set<Equipment> equipment) {
        return null;
    }
}