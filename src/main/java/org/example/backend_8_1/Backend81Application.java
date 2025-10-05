package org.example.backend_8_1;

import org.example.backend_8_1.model.Account;
import org.example.backend_8_1.service.BankService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Backend81Application {

    public static void main(String[] args) {
     ApplicationContext  appcontext =SpringApplication.run(Backend81Application.class, args);

        BankService BankService = appcontext.getBean(BankService.class);


        BankService.withdraw(10000);
        BankService.deposit(5000);


    }

}
