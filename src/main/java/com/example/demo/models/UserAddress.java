package com.example.demo.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Document(collection = "userAddresses")
@Data()
@AllArgsConstructor()
@NoArgsConstructor()
public class UserAddress {
    @Id
    private String id;

    @NotBlank(message = "details is required")
    private String details;

    @NotBlank(message = "phone is required")
    @Pattern(regexp = "^(010|011|012|015)[0-9]{8}$", message = "Invalid phone number format")
    private String phone;

    @NotBlank(message = "city is required")
    private String city;
}
