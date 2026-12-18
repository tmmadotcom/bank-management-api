package com.tamanna.bankapp;

//THE STARTING
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankappApplication {

	public static void main(String[] args) {

		System.out.println("Hello Tamanna, your bank application is working ! ! !");
		SpringApplication.run(BankappApplication.class, args); // launches the embed tomcat web server so your api can
																														// listen for request
	}

}
