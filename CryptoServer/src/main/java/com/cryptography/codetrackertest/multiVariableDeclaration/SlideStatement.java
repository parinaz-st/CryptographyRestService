package com.cryptography.codetrackertest.multiVariableDeclaration;

import java.util.Random;

public class SlideStatement {
    public static void main(String[] args) {
        int m, n= 0;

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
