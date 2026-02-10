package com.example.Blinkit.Repositary;

import com.example.Blinkit.Entity.Customer;
import com.example.Blinkit.Entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersRepositary extends JpaRepository<Orders,Long> {
}
