package com.projeto1.injection.entities;

public class Order {

    private Double basic;

    private Double discount;

    private String code;

    public Order(){

    }
    public Order(Double basic, Double discount, String code) {
        this.basic = basic;
        this.discount = discount;
        this.code = code;
    }

    public Double getBasic() {
        return basic;
    }

    public Double getdiscount() {
        return discount;
    }

    public String getCode() {
        return code;
    }
}
