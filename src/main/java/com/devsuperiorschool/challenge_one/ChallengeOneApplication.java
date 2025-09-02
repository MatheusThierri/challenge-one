package com.devsuperiorschool.challenge_one;

import com.devsuperiorschool.challenge_one.entities.Order;
import com.devsuperiorschool.challenge_one.services.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class ChallengeOneApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ChallengeOneApplication.class, args);
	}

	private OrderService orderService;

	public ChallengeOneApplication(OrderService orderService) {
		this.orderService = orderService;
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the order code: ");
		int code = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter the order price: ");
		double valueBasic = sc.nextDouble();
		sc.nextLine();

		System.out.println("Enter the order discount: ");
		double orderDiscount = sc.nextDouble();
		sc.nextLine();

		Order order = new Order(code, valueBasic, orderDiscount);

		System.out.println(
				"Order code " + order.getCode() +
				"\nTotal value: R$ " + String.format("%.2f", orderService.calculateOrderTotal(order))
		);
	}
}
