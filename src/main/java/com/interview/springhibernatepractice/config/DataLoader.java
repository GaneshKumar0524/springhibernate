package com.interview.springhibernatepractice.config;

import com.interview.springhibernatepractice.entity.Account;
import com.interview.springhibernatepractice.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    AccountRepository repo;

    @Override
    public void run(String... args) throws Exception {
        repo.save(new Account(null,"Ganesh",5000.0));
        repo.save(new Account(null,"Ramesh",6000.0));
        repo.save(new Account(null,"Suresh",7000.0));
    }
}
