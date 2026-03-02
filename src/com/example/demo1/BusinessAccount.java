package com.example.demo1;

public class BusinessAccount extends Account {
    private String businessName;

    public BusinessAccount(int accountNumber, double balance, String businessName) {
        super(accountNumber, balance);
        this.businessName = businessName;
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("Business Account Information:");
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Balance: $" + getBalance());
        System.out.println("Business Name: " + businessName);
    }
}
