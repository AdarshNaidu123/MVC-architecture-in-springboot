package com.example.Blinkit.Service;

import com.example.Blinkit.Entity.Product;
import com.example.Blinkit.Repositary.ProductRepositary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepositary productRepositary;

    public List<Product> getproductdetails() {
        return productRepositary.findAll();
    }
}
