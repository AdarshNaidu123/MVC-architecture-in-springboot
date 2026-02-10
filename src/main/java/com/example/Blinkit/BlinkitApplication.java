package com.example.Blinkit;

import com.example.Blinkit.Entity.Customer;
import com.example.Blinkit.Entity.Orders;
import com.example.Blinkit.Entity.Product;
import com.example.Blinkit.Repositary.CustomerRepositary;
import com.example.Blinkit.Repositary.OrdersRepositary;
import com.example.Blinkit.Repositary.ProductRepositary;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class BlinkitApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlinkitApplication.class, args);
	}
 /*@Bean

    public CommandLineRunner demo(ProductRepositary productRepositary){
        return args ->
        {
       Product obj= new Product(null,"curd",100.00,5L);
       productRepositary.save(obj);

        };
    }

    @Bean
    public CommandLineRunner demo1(CustomerRepositary customerRepositary){
        return args -> {
            Customer obj1=new Customer(null,"Adarsh","adarshnaidu74@gmail.com",9493111106L);
            customerRepositary.save(obj1);
        };
    }

    @Bean
    public CommandLineRunner demo2(ProductRepositary productRepositary, CustomerRepositary customerRepositary, OrdersRepositary ordersRepositary){
        return args -> {
            Product obj1=productRepositary.findById(1L).orElse(null);
            Customer obj2=customerRepositary.findById(1L).orElse(null);
            Orders obj3=new Orders(null,obj1,obj2,2, LocalDate.now());
            ordersRepositary.save(obj3);

        };
    }*/
}
