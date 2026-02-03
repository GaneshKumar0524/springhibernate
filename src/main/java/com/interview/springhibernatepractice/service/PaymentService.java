package com.interview.springhibernatepractice.service;


import com.interview.springhibernatepractice.entity.Account;
import com.interview.springhibernatepractice.repository.AccountRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


@Service
@Slf4j
public class PaymentService {

    @Autowired
    AccountRepository accountRepository;

    @Transactional(propagation=Propagation.REQUIRES_NEW)
    public void DeductCharge(Long accountId){
        Account acc = accountRepository.findById(accountId).get();
        acc.setBalance(acc.getBalance()-100);
        accountRepository.save(acc);
        log.info("Service: Deducted charge of 100 from accountId: "+accountId);

    }
}
