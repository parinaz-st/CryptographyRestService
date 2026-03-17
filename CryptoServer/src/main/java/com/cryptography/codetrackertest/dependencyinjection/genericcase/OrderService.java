package com.cryptography.codetrackertest.dependencyinjection.genericcase;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private List<ServiceInfo> serviceInfoList = new ArrayList<>();
    public void printOrderDetail(){
       for(ServiceInfo si : serviceInfoList){
           si.printOrderDetail();
       }
    }
}
