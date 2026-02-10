package com.example.Blinkit.Repositary;

import com.example.Blinkit.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface CustomerRepositary extends JpaRepository<Customer,Long> {

}
