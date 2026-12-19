package com.example.TomatoLLD.models;

import com.example.TomatoLLD.strategies.PaymentStrategy;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public abstract class Order {

    static int nextOrderId = 0;


    int orderId;
    List<MenuItems> items;
    User user;
    Restaurant restaurant;
    PaymentStrategy paymentStrategy;
    double total;
    String scheduled;

    public Order(){
        this.user = null;
        this.restaurant = null;
        this.paymentStrategy = null;
        this.total = 0.0;
        this.scheduled = "";
        this.orderId = ++nextOrderId;
    }

    public boolean processPayment(){
        if(paymentStrategy != null){
            paymentStrategy.pay(total);
            return true;
        } else {
            System.out.println("Please choose a payment mode first");
            return false;
        }
    }

    public abstract String getType();
}
