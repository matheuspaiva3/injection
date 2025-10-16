package com.projeto1.injection;

import com.projeto1.injection.entities.Order;
import com.projeto1.injection.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InjectionApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(InjectionApplication.class, args);
    }

    @Autowired
    OrderService orderService;

    @Override
    public void run(String... args) throws Exception {
        Order order = new Order(95.90,0.0,"1309");
        System.out.println(orderService.calculateOrder(order));
    }
}
