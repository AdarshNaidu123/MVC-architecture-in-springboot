package com.example.Blinkit.Controller;

import com.example.Blinkit.Entity.Customer;
import com.example.Blinkit.Service.CustomerService;
import com.example.Blinkit.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @GetMapping("/read")
    public List<Customer> getdetails(){
        return customerService.getcustomeretails();
    }

}
