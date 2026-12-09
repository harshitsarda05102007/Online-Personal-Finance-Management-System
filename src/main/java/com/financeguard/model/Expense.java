package com.financeguard.model;

public class Expense {
    private int id;
    private String title, category, date;
    private double amount;

    public Expense(int id, String title, String category, double amount, String date) {
        this.id = id; this.title = title; this.category = category; this.amount = amount; this.date = date;
    }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
}
