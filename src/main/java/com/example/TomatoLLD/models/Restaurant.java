package com.example.TomatoLLD.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Restaurant {

    private static int nextRestaurantId = 0;
    private int restaurantId;
    String name;
    String location;
    List<MenuItems> menu;

    public Restaurant(String name, String location){
        this.name = name;
        this.location = location;
        this.restaurantId = ++nextRestaurantId;
    }
}
