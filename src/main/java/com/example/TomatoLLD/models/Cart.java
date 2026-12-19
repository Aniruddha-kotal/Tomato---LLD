package com.example.TomatoLLD.models;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
public class Cart {
    Restaurant restaurant;
    List<MenuItem> items = new ArrayList<>();

    public Cart(){
        restaurant = null;
    }

    // add Items in cart
    public void addItem(MenuItem item){
        if(restaurant == null){
            System.out.println("Cart : Set a Restaurant before adding items");
        }
        items.add(item);
    }

    public double getTotalCost(){
        double sum = 0;
        for(MenuItem items : items){
            sum += items.getPrice();
        }
        return sum;
    }

    public boolean isEmpty(){
        return restaurant == null || items.isEmpty();
    }

    public void clear(){
        items.clear();
        restaurant = null;
    }

}
