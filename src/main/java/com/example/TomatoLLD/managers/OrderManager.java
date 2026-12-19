package com.example.TomatoLLD.managers;

import com.example.TomatoLLD.models.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    // it will have orders
    // Singleton design pattern
    private List<Order> orders = new ArrayList<>();

    private static OrderManager instance = null;

    private OrderManager(){

    }

    public static OrderManager getInstance(){
        if( instance == null){
            instance = new OrderManager();
        }
        return instance;
    }

    public void addOrder(Order order){
        orders.add(order);
    }

    public void listOrder(){
        System.out.println("\n--- All Orders ---");
        for(Order order : orders){
            System.out.println(order.getType() + " order for " + order.getUser().getName()
                                + " | Total: Rs" + order.getTotal()
                                + " | At: " + order.getScheduled());
        }
    }
}
