package com.interview.springhibernatepractice.exception;

import org.springframework.stereotype.Component;

public class BalanceException extends  Exception{

    public BalanceException(String message){
        super(message);
    }
}
