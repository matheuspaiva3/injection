package com.projeto1.injection.service;

import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public Double calculateShipping(Double total){
        Double shipping;
        if(total == null || total < 0.0){
            return 0.0;
        }
        if(total < 100.0){
            shipping = 20.0;
        } else if(total >= 100.0 && total <= 200.0){
            shipping = 12.0;
        }else {
            shipping = 0.0;
        }

        return shipping;
    }
}
