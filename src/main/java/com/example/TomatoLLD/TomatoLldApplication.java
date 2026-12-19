package com.example.TomatoLLD;

import com.example.TomatoLLD.models.Order;
import com.example.TomatoLLD.models.Restaurant;
import com.example.TomatoLLD.models.User;
import com.example.TomatoLLD.strategies.UpiPaymentStrategy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class TomatoLldApplication {

	public static void main(String[] args) {
		SpringApplication.run(TomatoLldApplication.class, args);

		TomatoApp tomato = new TomatoApp();


		// Happy flow

		User user = new User(101, "ani", "Hyderabad");
		System.out.println("User: " + user.getName() + " is active");

		// search restaurant
		List<Restaurant> restaurantList = tomato.searchRestaurant("Hyderabad");

		if(restaurantList.isEmpty()){
			System.out.println(("No restaurant available!"));
			return;
		}

		System.out.println("Restaurant Found");
		for(Restaurant restaurant : restaurantList){
			System.out.println("--" + restaurant.getName());
		}

		// User select a restaurant

		tomato.selectRestaurant(user, restaurantList.get(0));
		System.out.println("Selected Restaurant: " + restaurantList.get(0).getName());

		// User adds food items

		tomato.addToCart(user, "P1");
		tomato.addToCart(user, "P2");

		tomato.printUserCart(user);

		// User checkout

		Order order = tomato.checkoutNow(user, "Delivery", new UpiPaymentStrategy("12345678"));

		//User pays for Cart
		tomato.payForOrder(user, order);
	}

}
