package com.istad.pisey.e_commerce.repository;

import com.istad.pisey.e_commerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
