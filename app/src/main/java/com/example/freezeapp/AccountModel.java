package com.example.freezeapp;

public class AccountModel {
    private int id;
    private String name;
    private String accountNumber;
    private String status;

    public AccountModel(int id, String s, String name, String accountNumber) {
        this.id = id;
        this.name = name;
        this.accountNumber = accountNumber;
        this.status = status;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getAccountNumber() { return accountNumber; }
    public String getStatus() { return status; }
}
