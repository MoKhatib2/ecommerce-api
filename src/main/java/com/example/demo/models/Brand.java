package com.example.demo.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Document(collection = "brands")
@Data()
@AllArgsConstructor()
@NoArgsConstructor()
public class Brand {
    @Id
    private String id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100)
    private String name;

    @NotBlank(message = "Slug is required")
    @Size(min = 2, max = 100)
    private String slug;

    @NotBlank(message = "Image is required")
    private String image;

    public Brand(String name, String slug, String image) {
        this.name = name;
        this.slug = slug;
        this.image = image;
    }

}
