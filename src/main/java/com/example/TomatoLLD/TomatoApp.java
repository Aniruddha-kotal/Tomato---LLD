package com.example.TomatoLLD;

import com.example.TomatoLLD.Services.NotificationService;
import com.example.TomatoLLD.factories.NowOrderFactory;
import com.example.TomatoLLD.factories.OrderFactory;
import com.example.TomatoLLD.factories.ScheduledOrderFactory;
import com.example.TomatoLLD.managers.OrderManager;
import com.example.TomatoLLD.managers.RestaurantManager;
import com.example.TomatoLLD.models.*;
import com.example.TomatoLLD.strategies.PaymentStrategy;
import com.example.TomatoLLD.strategies.UpiPaymentStrategy;

import java.util.List;

public class TomatoApp {

    public TomatoApp(){
        initializeRestaurant();
    }

    private void initializeRestaurant() {

        Restaurant restaurant1 = new Restaurant("Karachi", "Hyderabad");
        restaurant1.addMenuItem(new MenuItem("P1", "Chole Bhature", 120));
        restaurant1.addMenuItem(new MenuItem("P2", "Samosa", 30));

        Restaurant restaurant2 = new Restaurant("Haldiram", "Kolkata");
        restaurant2.addMenuItem(new MenuItem("P1", "Raj Kachori", 80));
        restaurant2.addMenuItem(new MenuItem("P2", "Pav Bhaji", 100));
        restaurant2.addMenuItem(new MenuItem("P3", "Dhokla", 50));

        Restaurant restaurant3 = new Restaurant("Saravana Bhavan", "Chennai");
        restaurant3.addMenuItem(new MenuItem("P1", "Masala Dosa", 90));
        restaurant3.addMenuItem(new MenuItem("P2", "Idli Vada", 60));
        restaurant3.addMenuItem(new MenuItem("P3", "chicken boom boom", 54321));

        RestaurantManager restaurantManager = RestaurantManager.getInstance();
        restaurantManager.addRestaurant(restaurant1);
        restaurantManager.addRestaurant(restaurant2);
        restaurantManager.addRestaurant(restaurant3);
    }

    public List<Restaurant> searchRestaurant(String location){
        return RestaurantManager.getInstance().searchByLocation(location);
    }


    public void selectRestaurant(User user, Restaurant restaurant) {
        Cart cart = user.getCart();
        cart.setRestaurant(restaurant);
    }

    public void addToCart(User user, String itemCode) {
        Restaurant restaurant = user.getCart().getRestaurant();

        if(restaurant == null){
            System.out.println("Please add restaurant");
            return;
        }

        for(MenuItem item : restaurant.getMenu()){
            if(item.getCode().equals(itemCode)){
                user.getCart().addItem(item);
                break;
            }
        }
    }



    public Order checkoutNow(User user, String orderType, PaymentStrategy paymentStrategy) {
        return checkout(user, orderType, paymentStrategy, new NowOrderFactory());
    }

    public Order checkoutScheduled(User user, String orderType, PaymentStrategy paymentStrategy, String scheduleTime){
        return checkout(user, orderType, paymentStrategy, new ScheduledOrderFactory(scheduleTime));
    }

    public Order checkout(User user, String orderType, PaymentStrategy paymentStrategy, OrderFactory orderFactory){
        if(user.getCart().isEmpty()) return null;

        Cart userCart = user.getCart();
        Restaurant orderedRestaurant = userCart.getRestaurant();
        List<MenuItem> itemOrdered = userCart.getItems();
        double totalCost = userCart.getTotalCost();

        Order order = orderFactory.createOrder(user, userCart, orderedRestaurant, itemOrdered, paymentStrategy, totalCost, orderType);
        OrderManager.getInstance().addOrder(order);
        return order;
    }


    public void payForOrder(User user, Order order) {
        boolean isPaymentSuccess = order.processPayment();

        if(isPaymentSuccess){
            NotificationService.notify(order);
            user.getCart().clear();
        }
    }

    public void printUserCart(User user) {
        System.out.println("Item in cart");
        System.out.println("--------------------------------");
        for(MenuItem item : user.getCart().getItems()){
            System.out.println(item.getCode() + " : " + item.getName() + " : Rs." + item.getPrice());
        }

        System.out.println("--------------------------------");
        System.out.println("Grand total : Rs." + user.getCart().getTotalCost());
    }
}
