package com.example.demo.models;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "wishlists")
@Data()
@AllArgsConstructor()
@NoArgsConstructor()
public class Wishlist {

    @Id()
    private String id;

    @NotBlank(message = "cartOwner is required")
    private String wishlistOwner;

    @NotBlank(message = "products is required")
    private List<String> products;

}
