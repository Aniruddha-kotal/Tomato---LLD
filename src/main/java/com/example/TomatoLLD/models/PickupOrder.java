package com.example.TomatoLLD.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PickupOrder extends Order{
    private String restaurantAddress;

    public PickupOrder(){
        restaurantAddress = "";
    }
    @Override
    public String getType() {
        return "Pickup";
    }
}
