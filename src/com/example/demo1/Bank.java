package com.example.demo1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Bank { 
    private List<CUSTOMER> customers;

    public Bank() {
        this.customers = new ArrayList<>();
    }

    public void addCustomer(CUSTOMER customer) {
        if (customer != null) {
            customers.add(customer);
        }
    }

    public String searchCustomer(String name) {
        for(int i=0;i<customers.size();i++){
            if(customers.get(i).getN().equals(name)){
                return (name + " is found");
            }
        }
        return "The customer is not found";
        
    }

public void sortCustomer() {
    int n = customers.size();
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            if (customers.get(j).getBalance() < customers.get(j + 1).getBalance()) {
                CUSTOMER temp = customers.get(j);
                customers.set(j, customers.get(j + 1));
                customers.set(j + 1, temp);
            }
        }
    }

    System.out.println("Customers sorted by balance (descending):");
    for (int i = 0; i < customers.size(); i++) {
        System.out.println("Name: " + customers.get(i).getN() + ", Balance: " + customers.get(i).getBalance());
    }
}






    public void displayAllCustomers() {
        System.out.println("all customers");
        for(int i=0;i<customers.size();i++){
            System.out.println(customers.get(i).getN());
        }
    }
}
