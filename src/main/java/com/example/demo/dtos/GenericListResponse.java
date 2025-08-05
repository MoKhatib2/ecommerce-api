package com.example.demo.dtos;

import lombok.Data;

import java.util.List;

@Data
public class GenericListResponse<T> {
        private int results;
        private MetaData metadata;
        private List<T> data;
}
