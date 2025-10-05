package com.signUp.SignUpForm.Controller;

import com.signUp.SignUpForm.Model_Classes.Customer;
import com.signUp.SignUpForm.Service.Customer_service;
import com.signUp.SignUpForm.SignUpFormApplication;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class homeController {

    @Autowired
    private Customer_service customerService;

    @RequestMapping("/")
    public String home(){
        return "index.jsp";
    }

    @RequestMapping("customer_details")
    public String customer_details(String name, String email, String phoneno){
        Customer customer = new Customer();
        customer.setName(name);
        customer.setEmail(email);
        customer.setPhone(phoneno);
//        mv.addObject("customer", customer);
//        mv.setViewName("result.jsp");

//         Use the service to add the customer to the database
        customerService.add(customer);
        return "result.jsp";
    }
}
