import java.util.Date;
import java.util.List;

enum TemplateType { }
enum WorkoutFeedback { }

class Workout { }
class UserProfile { }
class ExerciseCatalog { }

public class WorkoutPlan {
    private String id;
    private Date periodStart;
    private Date periodEnd;
    private List<Workout> workouts;
    private TemplateType templateType;
    private UserProfile generatedFromUserProfile;
    private ExerciseCatalog generateUserProfileCatalog;

    public void adaptOnFeedback(WorkoutFeedback feedback) {
    }

    public List<Workout> getUpcoming(int days) {
        return null;
    }
}
