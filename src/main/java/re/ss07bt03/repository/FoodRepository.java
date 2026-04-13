package re.ss07bt03.repository;

import org.springframework.stereotype.Repository;
import re.ss07bt03.model.entity.Food;
import java.util.ArrayList;
import java.util.List;

@Repository
public class FoodRepository {
    private static final List<Food> foodList = new ArrayList<>();

    public void addFood(Food food) {
        foodList.add(food);
    }

    public List<Food> getFoodList() {
        return foodList;
    }
}
