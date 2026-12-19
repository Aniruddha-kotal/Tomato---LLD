package com.example.TomatoLLD.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeliveryOrder extends Order{
    private String userAddress;

    public DeliveryOrder(){
        userAddress = "";
    }

    @Override
    public String getType() {
        return "Delivery";
    }

}
