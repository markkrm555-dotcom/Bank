package com.example.demo1;

public class PersonalAccount extends Account {
    protected String accountOwnerName;

    public PersonalAccount(int accountNumber, double balance, String accountOwnerName) {
        super(accountNumber, balance);
        this.accountOwnerName = accountOwnerName;
    }

    public void displayAccountInfo() {
        System.out.println("Personal Account Information:");
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Balance: $" + getBalance());
        System.out.println("Account Owner Name: " + accountOwnerName);
    }
}