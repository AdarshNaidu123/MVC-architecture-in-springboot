package com.example.Blinkit.Controller;

import com.example.Blinkit.Entity.Product;
import com.example.Blinkit.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/read")
    public List<Product> getdetails(){
        return productService.getproductdetails();
    }
    @PostMapping("/insert")
    public List<Product>
}
