package com.example.demo.controllers;

import com.example.demo.dtos.GenericListResponse;
import com.example.demo.dtos.GenericSingalResponse;
import com.example.demo.models.Brand;
import com.example.demo.services.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/brands")
public class BrandController {

    final private BrandService brandService;

    @Autowired
    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @GetMapping
    public ResponseEntity<GenericListResponse<Brand>> findAll() {
        List<Brand> brands = brandService.findAll();
        GenericListResponse<Brand> response = new GenericListResponse<>();
        response.setData(brands);
        response.setResults(brands.size());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GenericSingalResponse<Brand>> findById(@PathVariable("id")  String id) {
        Brand brand = brandService.findById(id);
        GenericSingalResponse<Brand> response = new GenericSingalResponse<Brand>();
        response.setData(brand);
        return ResponseEntity.ok(response);
    }


}
