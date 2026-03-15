package com.cryptography.codetrackertest.dependencyinjection.autowired;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Main {
    @Autowired
    Calculator calculator;
    String print(){
        return String.valueOf(calculator.print());
    }

}
