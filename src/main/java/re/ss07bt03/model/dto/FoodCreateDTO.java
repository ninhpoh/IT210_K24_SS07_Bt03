package re.ss07bt03.model.dto;

import org.springframework.web.multipart.MultipartFile;

public class FoodCreateDTO {
    private String name;
    private String category;
    private double price;
    private MultipartFile image;

    // Getter & Setter
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public MultipartFile getImage() { return image; }
    public void setImage(MultipartFile image) { this.image = image; }
}
