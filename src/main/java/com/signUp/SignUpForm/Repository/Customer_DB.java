package com.signUp.SignUpForm.Repository;


import com.signUp.SignUpForm.Model_Classes.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class Customer_DB {

    private JdbcTemplate jdbc;
    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void save(Customer customer) {
        System.out.println("In repo ");
        String query = "INSERT INTO customer(name, email, phoneno) VALUES (?,?,?)";

        jdbc.update(query, customer.getName(), customer.getEmail(), customer.getPhone());
        System.out.println( "Congrats Record Inserted :)" );
    }
}
