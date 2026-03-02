package com.example.demo1;

public class Transaction {
    String type;
    double amount;
    
    Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
    }
    
    public String getType() {
        return type;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void printAllInfo(){
        System.out.println("Type: " + type);
        System.out.println("Amount: $" + amount);
    }
}

