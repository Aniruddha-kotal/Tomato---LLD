package com.example.TomatoLLD.models;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {
    int userId;
    String name;
    String address;
    Cart cart;

    public User(int userId, String name, String address){
        this.userId = userId;
        this.name = name;
        this.address = address;
        this.cart = new Cart();

    }

}
