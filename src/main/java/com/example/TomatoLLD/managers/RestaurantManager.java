package com.example.TomatoLLD.managers;

import com.example.TomatoLLD.models.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class RestaurantManager {
    public List<Restaurant> restaurants = new ArrayList<>();

    private static RestaurantManager instance = null;

    private RestaurantManager(){
        // private constructor
    }

    public static RestaurantManager getInstance(){
        if(instance == null){
            instance = new RestaurantManager();
        }
        return instance;
    }


    public void addRestaurant(Restaurant restaurant){
        restaurants.add(restaurant);
    }

    public List<Restaurant> searchByLocation(String loc){
        List<Restaurant> result = new ArrayList<>();

        loc = loc.toLowerCase();

        for(Restaurant res : restaurants){
            if(res.getLocation().toLowerCase().equals(loc)){
                result.add(res);
            }
        }

        return result;
    }


}
