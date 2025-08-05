package com.example.demo.models;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Document(collection = "orders")
@Data()
@AllArgsConstructor()
@NoArgsConstructor()
public class Order {
    @Id
    private String _id;

    @NotBlank(message = "id is required")
    private int id;

    @NotBlank(message = "price is required")
    @Min(0)
    private double price;

    @NotBlank(message = "taxPrice is required")
    @Min(0)
    private double taxPrice;

    @NotBlank(message = "totalOrderPrice is required")
    @Min(0)
    private double totalOrderPrice;

    @NotBlank(message = "paymentMethodType is required")
    private String paymentMethodType;

    @NotBlank(message = "isPaid is required")
    private boolean isPaid;

    @NotBlank(message = "isDelivered is required")
    private boolean isDelivered;

    @NotBlank(message = "shippingAddress is required")
    private UserAddress shippingAddress;

}
