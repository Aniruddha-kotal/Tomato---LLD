package com.example.TomatoLLD.models;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MenuItem {
    String code;
    String name;
    int price;

    public MenuItem(String code, String name, int price){
        this.code = code;
        this.name = name;
        this.price = price;
    }
}
