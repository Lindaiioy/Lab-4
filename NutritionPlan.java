import java.util.Date;
import java.util.List;

enum MealItem { }
enum MealType { }

class Recipe { }

public class NutritionPlan {
    private String id;
    private Date date;
    private List<MealItem> meals;
    private String notes;

    public void adjustWeightChange(double deltaKg) {
    }

    public void replaceRecipe(MealType mealType, Recipe newRecipe) {
    }
}