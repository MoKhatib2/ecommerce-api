package com.example.demo;

import com.example.demo.models.Brand;
import com.example.demo.repositories.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

	@Autowired
	private BrandRepository brandRepository;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		brandRepository.deleteAll();
//
//		// save a couple of customers
//		brandRepository.save(new Brand("Nike", "Nike", "No Image"));
//		brandRepository.save(new Brand("Nike", "Nike", "No Image"));

		// fetch all customers
		System.out.println("Brands found with findAll():");
		System.out.println("-------------------------------");
		for (Brand customer : brandRepository.findAll()) {
			System.out.println(customer);
		}
		System.out.println();
	}
}
