package com.cryptography.codetrackertest.dependencyinjection.newclass;

public class Main {
    Calculator calculator = new Calculator();
    String print(){
        return String.valueOf(calculator.print());
    }
}
