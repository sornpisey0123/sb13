package com.istad.pisey.e_commerce.feature.product;

import com.istad.pisey.e_commerce.feature.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
