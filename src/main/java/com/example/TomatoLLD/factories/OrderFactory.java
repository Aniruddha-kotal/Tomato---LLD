package com.example.TomatoLLD.factories;

import com.example.TomatoLLD.models.*;
import com.example.TomatoLLD.strategies.PaymentStrategy;

import java.util.List;

public interface OrderFactory {
    Order createOrder(User user, Cart cart, Restaurant restaurant, List<MenuItem> menuItems,
                      PaymentStrategy paymentStrategy, double totalCost, String orderType);

}
