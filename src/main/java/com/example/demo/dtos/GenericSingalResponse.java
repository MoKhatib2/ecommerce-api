package com.example.demo.dtos;

import lombok.Data;

@Data
public class GenericSingalResponse<T> {
    private T data;
}
