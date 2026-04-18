package com.veda.expense.model;

public class Person {
    private String name;
    private double totalPaid;
    private double totalShare;

    public Person() {}

    public Person(String name) {
        this.name = name;
        this.totalPaid = 0.0;
        this.totalShare = 0.0;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getTotalPaid() { return totalPaid; }
    public void addPaid(double amount) { this.totalPaid += amount; }

    public double getTotalShare() { return totalShare; }
    public void addShare(double share) { this.totalShare += share; }

    public double getBalance() {
        return Math.round((totalPaid - totalShare) * 100.0) / 100.0;
    }
}
