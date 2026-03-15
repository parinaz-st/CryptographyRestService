package com.cryptography.codetrackertest.dependencyinjection.extend;

public class Main extends Calculator{

    public Main(int a, int b) {
        super(a, b);
    }

    public String print() {
        return String.valueOf(super.print());
    }

}
