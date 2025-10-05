package com.signUp.SignUpForm.Service;

import com.signUp.SignUpForm.Model_Classes.Customer;
import com.signUp.SignUpForm.Repository.Customer_DB;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Customer_service {

    @Autowired
    private Customer_DB repo;

    public void add(Customer customer) {
        System.out.println("In service ");
        repo.save(customer);
    }
}
