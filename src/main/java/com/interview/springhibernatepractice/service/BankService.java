package com.interview.springhibernatepractice.service;

import org.springframework.transaction.annotation.Isolation;
import com.interview.springhibernatepractice.entity.Account;
import com.interview.springhibernatepractice.exception.BalanceException;
import com.interview.springhibernatepractice.repository.AccountRepository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional; // ✅ CORRECT
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BankService {

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    PaymentService paymentService;

    @Transactional(rollbackFor = BalanceException.class,
    propagation = Propagation.REQUIRED,
    isolation = Isolation.READ_COMMITTED)
    public void transfer(Long fromAccountId,Long toAccountId,Double amount) throws BalanceException {
        //business logic
        Account from = accountRepository.findById(fromAccountId).get();
        Account to = accountRepository.findById(toAccountId).get();
        from.setBalance(from.getBalance() - amount);
        accountRepository.save(from);
//        if(amount > 1000){
//            throw new RuntimeException("Transfer limit exceeded");
//        }
        paymentService.DeductCharge(fromAccountId);
        throw new RuntimeException("Transfer Failed");

        //throw new BalanceException("Insufficient Balance");

//        to.setBalance(to.getBalance()+amount);
//        accountRepository.save(to);
    }
}
