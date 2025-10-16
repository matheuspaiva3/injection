package com.projeto1.injection.service;

import com.projeto1.injection.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class DiscountService {

    public Double applyDiscount(Order order){

        Double discountValue = order.getTotal() * (order.getdiscount() / 100);
        Double discountedValue = order.getTotal() - discountValue;

        return discountedValue;
    }
}
