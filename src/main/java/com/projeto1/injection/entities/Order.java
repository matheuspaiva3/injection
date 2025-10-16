package com.projeto1.injection.entities;

public class Order {

    private Double total;

    private Double discount;

    private String code;

    public Order(){

    }
    public Order(Double total, Double discount, String code) {
        this.total = total;
        this.discount = discount;
        this.code = code;
    }

    public Double getTotal() {
        return total;
    }

    public Double getdiscount() {
        return discount;
    }

    public String getCode() {
        return code;
    }
}
