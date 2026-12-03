package com.example.SpringBootCore2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootCore2Application {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringBootCore2Application.class, args);

		OrderService Order = context.getBean(OrderService.class);

		Order.PlaceOrder();
	}

	@Bean
	public UserService getUserServiceBean(){
		return new UserService();

	}

}
