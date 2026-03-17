package com.canedo.microservices.productservice.repositories;

import com.canedo.microservices.productservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {


}
