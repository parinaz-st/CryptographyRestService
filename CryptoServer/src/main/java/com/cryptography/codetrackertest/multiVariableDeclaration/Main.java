package com.cryptography.codetrackertest.multiVariableDeclaration;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int m = 0;
        int n = 0;

        m = new Random().nextInt();
        n = new Random().nextInt();
        if(m < n){
            System.out.println("smaller ransom: "+ m);
        }
        else{
            System.out.println("smaller ransom: "+ n);
        }

    }
}
