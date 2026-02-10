package com.example.Blinkit.Repositary;

import com.example.Blinkit.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepositary extends JpaRepository<Product,Long> {
}
