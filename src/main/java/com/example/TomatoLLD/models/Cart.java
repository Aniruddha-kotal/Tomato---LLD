package com.example.TomatoLLD.models;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
public class Cart {
    Restaurant restaurant;
    List<MenuItems> items = new ArrayList<>();

    public Cart(){
        restaurant = null;
    }

    // add Items in cart
    void addItem(MenuItems item){
        if(restaurant == null){
            System.out.println("Cart : Set a Restaurant before adding items");
        }
        items.add(item);
    }

    double getTotalCost(){
        double sum = 0;
        for(MenuItems items : items){
            sum += items.getPrice();
        }
        return sum;
    }

    boolean isEmpty(){
        return restaurant == null || items.isEmpty();
    }

    public void clear(){
        items.clear();
        restaurant = null;
    }

}
