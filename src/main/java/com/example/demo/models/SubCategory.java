package com.example.demo.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Document(collection = "subcategories")
@Data()
@AllArgsConstructor()
@NoArgsConstructor()
public class SubCategory {
    @Id
    private String id;

    @NotBlank(message = "name is required")
    @Size(min = 2, max = 100)
    private String name;

    @NotBlank(message = "slug is required")
    @Size(min = 2, max = 100)
    private String slug;

    @NotBlank(message = "category is required")
    private String category;

}
