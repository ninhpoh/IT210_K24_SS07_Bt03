package re.ss07bt03.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import re.ss07bt03.model.dto.FoodCreateDTO;
import re.ss07bt03.service.FoodService;

@Controller
public class FoodController {
    @Autowired
    private FoodService foodService;

    @GetMapping("/food-form")
    public String showForm(Model model) {
        model.addAttribute("food", new FoodCreateDTO());
        return "food-form";
    }

    @PostMapping("/add-food")
    public String addFood(FoodCreateDTO dto, Model model) {
        try {
            if (dto.getImage() == null || dto.getImage().isEmpty()) {
                model.addAttribute("error", "Vui lòng chọn ảnh!");
                return "food-form";
            }

            String fileName = dto.getImage().getOriginalFilename();
            if (!(fileName.endsWith(".jpg") || fileName.endsWith(".png") || fileName.endsWith(".jpeg"))) {
                model.addAttribute("error", "Chỉ chấp nhận file ảnh (.jpg, .png, .jpeg)");
                return "food-form";
            }

            if (dto.getPrice() < 0) {
                model.addAttribute("error", "Giá phải >= 0");
                return "food-form";
            }

            foodService.addFood(dto);

            model.addAttribute("foods", foodService.getAllFoods());
            model.addAttribute("message", "Thêm món ăn thành công!");
            return "food-success";

        } catch (Exception e) {
            model.addAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
            return "food-form";
        }
    }
}
