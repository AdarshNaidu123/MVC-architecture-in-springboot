package com.example.Blinkit.Controller;

import com.example.Blinkit.Entity.Orders;
import com.example.Blinkit.Service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrdersController {
    @Autowired
    private  OrdersService ordersService;
@GetMapping("/read")
    public List<Orders> getdetails(){
        return ordersService.getorderdetails();
    }

}
