package com.example.Blinkit.Service;

import com.example.Blinkit.Entity.Customer;
import com.example.Blinkit.Repositary.CustomerRepositary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepositary customerRepositary;

    public List<Customer>  getcustomeretails(){
        return customerRepositary.findAll();
    }
}
