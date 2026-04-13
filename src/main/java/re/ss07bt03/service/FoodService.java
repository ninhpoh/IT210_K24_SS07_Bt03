package re.ss07bt03.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.ss07bt03.model.dto.FoodCreateDTO;
import re.ss07bt03.model.entity.Food;
import re.ss07bt03.repository.FoodRepository;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class FoodService {
    @Autowired
    private FoodRepository foodRepository;

    public List<Food> getAllFoods() {
        return foodRepository.getFoodList();
    }

    public void addFood(FoodCreateDTO dto) throws IOException {
        String uploadDir = "C:/Users/PC/Desktop/Ss07-bt03/src/main/resources/uploads/";
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String fileName = dto.getImage().getOriginalFilename();
        dto.getImage().transferTo(new File(uploadDir + fileName));

        Food food = new Food(dto.getName(), dto.getCategory(), dto.getPrice(), fileName);
        foodRepository.addFood(food);
    }
}
