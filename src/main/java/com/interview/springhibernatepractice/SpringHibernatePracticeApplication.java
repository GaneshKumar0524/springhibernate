package com.interview.springhibernatepractice;

import com.interview.springhibernatepractice.entity.Account;
import com.interview.springhibernatepractice.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringHibernatePracticeApplication {


    @Autowired
    private AccountRepository accountRepository;

    public static void main(String[] args) {
        SpringApplication.run(SpringHibernatePracticeApplication.class, args);
    }

}
