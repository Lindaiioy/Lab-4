import java.util.Set;

enum Goal { }
enum Level { }
enum Equipment { }

class Exercise { }

public class UserProfile {
    private String id;
    private String name;
    private int age;
    private int heightCm;
    private double weightKg;
    private Goal goal;
    private Level level;
    private Set<Equipment> equipment;
    private boolean notificationsEnabled;

    public void updateWeight(double newWeight) {
    }

    public boolean canPerform(Exercise ex) {
        return false;
    }
}