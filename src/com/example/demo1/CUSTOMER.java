/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.demo1;

import java.util.ArrayList;

/**
 *
 * @author user
 */
public class CUSTOMER {
    int id ;
    String n ;
    int password;
    double balance ;
    String num;
    private ArrayList<Account>account;
    public CUSTOMER(int id, String n, int password, double balance, String num) {
        this.id = id;
        this.n = n;
        this.password = password;
        this.balance = balance;
        this.num = num;
        this.account = new ArrayList<>();
    }
//public CUSTOMER (int id,String name,String address){
//       this.id=id;
//}
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getN() {
        return n;
    }

    public void setN(String n) {
        this.n = n;
    }

    public int getPassword() {
        return password;
    }

    public void setPassword(int password) {
        this.password = password;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }
public double getTotalBalance(){
         double totalBalance=0;
         for(int i=0;i<account.size();i++){
             totalBalance+=account.get(i).getBalance();
         }
         return totalBalance;
    }
 public void addAccount(Account account){
        this.account.add(account);
    }
}