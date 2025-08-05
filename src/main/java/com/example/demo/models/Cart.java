package com.example.demo.models;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "carts")
@Data()
@AllArgsConstructor()
@NoArgsConstructor()
public class Cart {

    @Id()
    private String id;

    @NotBlank(message = "cartOwner is required")
    private String cartOwner;

    @NotBlank(message = "products is required")
    private List<Product> products;

    @NotBlank(message = "totalCartPrice is required")
    @Min(0)
    private double totalCartPrice;
}
