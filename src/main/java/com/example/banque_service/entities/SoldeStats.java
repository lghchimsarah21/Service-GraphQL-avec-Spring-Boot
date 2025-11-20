package com.example.banque_service.entities;

public class SoldeStats {
    private long count;
    private double sum;
    private double average;

    public SoldeStats(long count, double sum, double average) {
        this.count = count;
        this.sum = sum;
        this.average = average;
    }

    public long getCount() {
        return count;
    }

    public double getSum() {
        return sum;
    }

    public double getAverage() {
        return average;
    }
}