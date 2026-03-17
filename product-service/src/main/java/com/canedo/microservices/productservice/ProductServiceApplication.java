package com.canedo.microservices.productservice;

import com.canedo.microservices.productservice.entities.Product;
import com.canedo.microservices.productservice.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }

    // TODO: Only for testing
    @Bean
    public CommandLineRunner loadData(ProductRepository repository) {
        return args -> {
            repository.save(Product.builder().name("Laptop").description("Gaming PC").price(1200.0).build());
            repository.save(Product.builder().name("Mouse").description("Wireless Mouse").price(25.0).build());
        };
    }
}
