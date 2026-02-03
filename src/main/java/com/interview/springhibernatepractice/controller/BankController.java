package com.interview.springhibernatepractice.controller;


import com.interview.springhibernatepractice.exception.BalanceException;
import com.interview.springhibernatepractice.repository.AccountRepository;
import com.interview.springhibernatepractice.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
public class BankController {

    @Autowired
    BankService bankService;

    public BankController(AccountRepository accountRepository) {

    }
    public BankController() {}

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestParam Long fromAccountId,
                                           @RequestParam Long toAccountId,
                                           @RequestParam Double amount) throws BalanceException {
        bankService.transfer(fromAccountId, toAccountId, amount);
        return ResponseEntity.ok("Transfer Successful");
    }

    @GetMapping("/health")
    public String healthCheck() {
        return "Bank Service is up and running!";
    }
}

