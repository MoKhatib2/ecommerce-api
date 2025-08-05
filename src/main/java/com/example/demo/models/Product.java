package com.example.demo.models;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

@Document(collection = "products")
@Data()
@AllArgsConstructor()
@NoArgsConstructor()
public class Product {
    @Id
    private String id;

    @NotBlank(message = "Title is required")
    @Size(min = 2, max = 100)
    private String title;

    @NotBlank(message = "Slug is required")
    @Size(min = 2, max = 100)
    private String slug;

    @NotBlank(message = "Description is required")
    @Size(min = 2, max = 300)
    private String description;

    @NotBlank(message = "quantity is required")
    @Min(0)
    private int quantity;

    @NotBlank(message = "price is required")
    @Min(0)
    private int price;

    @NotBlank(message = "sold is required")
    @Min(0)
    private int sold;

    @NotBlank(message = "ratingsAverage is required")
    @Min(0)
    private double ratingsAverage;

    @NotBlank(message = "ratingsQuantity is required")
    @Min(0)
    private int ratingsQuantity;

    @NotBlank(message = "imageCover is required")
    private String imageCover;

    @NotBlank(message = "images is required")
    private List<String> images;

    @NotBlank(message = "category is required")
    private Category category;

    @NotBlank(message = "subcategory is required")
    private List<SubCategory> subcategory;

    @NotBlank(message = "brand is required")
    private Brand brand;

}
