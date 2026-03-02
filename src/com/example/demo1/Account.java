package com.example.demo1;

import java.util.ArrayList;

public abstract class Account {
        protected int accountNumber;
        protected double balance;
        protected ArrayList<Transaction> tran;
    
        public Account(int accountNumber, double balance){
            this.accountNumber = accountNumber;
            this.balance = balance;
            tran = new ArrayList<>();
        }
        public void deposit(double amount) {
            balance += amount;
            tran.add(new Transaction("Deposit", amount));
            System.out.println("Deposited $" + amount);
            System.out.println("New balance: $" + balance);
        }
        public void withdraw(double amount) {
            try{
                if (amount <= balance) {
                    balance -= amount;
                    tran.add(new Transaction("Withdraw", amount));
                    System.out.println("Withdrawn $" + amount);
                    System.out.println("New balance: $" + balance);
                }
                else {
                    throw new Exception();
                }
            } catch (Exception e) {
                System.out.println("The balance is not enough.");
                System.out.println("The balance allowed is $" + balance);
            }
        }
            public double getBalance() {
                return balance;
            }
            public int getAccountNumber() {
                return accountNumber;
            }
            public void setAccountNumber(int accountNumber) {
                this.accountNumber = accountNumber;
            }
            public void setBalance(double balance) {
                this.balance = balance;
            }
            public abstract void displayAccountInfo();

            public void printTransaction() {
                System.out.println("Transaction History:");
                for (int i = 0; i < tran.size(); i++) {
                    tran.get(i).printAllInfo();
                }
            }
    }
