package com.sandy.springbootdemo1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Springbootdemo1Application {

	public static void main(String[] args) {
		//ApplicationContext context =
				SpringApplication.run(Springbootdemo1Application.class, args);

	//	PaymentGateway paymentGateway = context.getBean(PaymentGateway.class);
	//	paymentGateway.print();

		System.out.println("Spring boot is running");


		// to avoid using context we use runnable wala ch
	}

}
