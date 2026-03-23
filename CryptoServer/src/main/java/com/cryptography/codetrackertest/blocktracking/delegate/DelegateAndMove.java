package com.cryptography.codetrackertest.blocktracking.delegate;

import java.util.List;

public class DelegateAndMove {
    public String getTheYoungestEmployeeSalary(List<People> peoples) {
        Utilitu utilitu = new Utilitu();
        return utilitu.getTheYoungestEmployeeSalary(peoples);
    }

}
