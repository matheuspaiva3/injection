package com.projeto1.injection.service;

import com.projeto1.injection.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    ShippingService shippingService;

    public String calculateOrder(Order order){

        Double discountValue = order.getTotal() * (order.getdiscount() / 100);
        Double discountedValue = order.getTotal() - discountValue;
        Double shippingPrice = shippingService.calculateShipping(order.getTotal());
        Double price = discountedValue + shippingPrice;

        String result = String.format("Pedido código %s \nValor total: R$ %.2f", order.getCode(),price);
        return result;
    }
}
