// Recipe.java
import java.util.List;
import java.util.Set;

enum Nutrition { }
enum Ingredient { }
enum Tag { }
enum Allergen { }
enum NutritionProfile { }

class UserProfile { }

public class Recipe {
    private String id;
    private String name;
    private Nutrition perServing;
    private List<Ingredient> ingredients;
    private Set<Tag> tags;
    private Set<Allergen> allergens;
    private NutritionProfile nutritionProfile;
    private boolean records;

    public void scaleServings(double servings) {
    }

    public boolean matchesPreferences(UserProfile profile) {
        return false;
    }
}