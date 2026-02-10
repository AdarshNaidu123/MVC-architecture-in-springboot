package com.example.Blinkit.Service;

import com.example.Blinkit.Entity.Orders;
import com.example.Blinkit.Repositary.OrdersRepositary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdersService {
    @Autowired
    private OrdersRepositary ordersRepositary;
    public List<Orders> getorderdetails(){
        return ordersRepositary.findAll();

    }

}
