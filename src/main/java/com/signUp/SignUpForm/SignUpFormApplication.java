package com.signUp.SignUpForm;

import com.signUp.SignUpForm.Controller.homeController;
import com.signUp.SignUpForm.Model_Classes.Customer;
import com.signUp.SignUpForm.Service.Customer_service;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication(scanBasePackages = {"com.signUp.SignUpForm"})
public class SignUpFormApplication  {
	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SignUpFormApplication.class, args);

	}
}
