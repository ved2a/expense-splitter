package com.veda.expense.model;

import java.util.List;

public class Expense {
    private String description;
    private double amount;
    private String paidBy;
    private List<String> splitAmong;

    public Expense() {}

    public Expense(String description, double amount, String paidBy, List<String> splitAmong) {
        this.description = description;
        this.amount = amount;
        this.paidBy = paidBy;
        this.splitAmong = splitAmong;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getPaidBy() { return paidBy; }
    public void setPaidBy(String paidBy) { this.paidBy = paidBy; }

    public List<String> getSplitAmong() { return splitAmong; }
    public void setSplitAmong(List<String> splitAmong) { this.splitAmong = splitAmong; }
}
