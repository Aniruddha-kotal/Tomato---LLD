package com.example.TomatoLLD.models;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Restaurant {

    private static int nextRestaurantId = 0;
    private int restaurantId;
    String name;
    String location;
    List<MenuItem> menu =new ArrayList<>();

    public Restaurant(String name, String location){
        this.name = name;
        this.location = location;
        this.restaurantId = ++nextRestaurantId;
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }
}
