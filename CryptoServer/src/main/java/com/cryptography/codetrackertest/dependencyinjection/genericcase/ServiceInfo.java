package com.cryptography.codetrackertest.dependencyinjection.genericcase;
public class ServiceInfo {
    private String serviceName;
    private String servicePrice;

    public ServiceInfo(String serviceName, String servicePrice) {
        this.serviceName = serviceName;
        this.servicePrice = servicePrice;
    }

    public void printOrderDetail(){
        System.out.printf("Service Name: " + this.serviceName);
        System.out.printf("Service Price: " + this.servicePrice);
    }

}
