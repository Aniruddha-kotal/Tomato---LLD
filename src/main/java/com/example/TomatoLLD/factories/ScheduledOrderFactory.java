package com.example.TomatoLLD.factories;

import com.example.TomatoLLD.models.*;
import com.example.TomatoLLD.strategies.PaymentStrategy;

import java.util.List;

public class ScheduledOrderFactory implements OrderFactory{

    private String scheduleTime;

    public ScheduledOrderFactory(String scheduleTime){
        this.scheduleTime = scheduleTime;
    }


    @Override
    public Order createOrder(User user, Cart cart, Restaurant restaurant, List<MenuItem> menuItems, PaymentStrategy paymentStrategy, double totalCost, String orderType) {
        Order order = null;

        if (orderType.equals("Delivery")) {
            DeliveryOrder deliveryOrder = new DeliveryOrder();
            deliveryOrder.setUserAddress(user.getAddress());
            order = deliveryOrder;
        } else {
            PickupOrder pickupOrder = new PickupOrder();
            pickupOrder.setRestaurantAddress(restaurant.getLocation());
            order = pickupOrder;
        }

        order.setUser(user);
        order.setRestaurant(restaurant);
        order.setItems(menuItems);
        order.setPaymentStrategy(paymentStrategy);
        order.setScheduled(scheduleTime); // This is for Schedule delivery in the future.
        order.setTotal(totalCost);
        return order;
    }
}
