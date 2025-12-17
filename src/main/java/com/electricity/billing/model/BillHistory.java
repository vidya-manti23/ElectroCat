package com.electricity.billing.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bill_history")
public class BillHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String date;
    private String meterNumber;
    private double unitsConsumed;
    private double amount;

    // Constructors, Getters, Setters, toString()

    public BillHistory() {}

    public BillHistory(String date, String meterNumber, double unitsConsumed, double amount) {
        this.date = date;
        this.meterNumber = meterNumber;
        this.unitsConsumed = unitsConsumed;
        this.amount = amount;
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getMeterNumber() {
        return meterNumber;
    }

    public void setMeterNumber(String meterNumber) {
        this.meterNumber = meterNumber;
    }

    public double getUnitsConsumed() {
        return unitsConsumed;
    }

    public void setUnitsConsumed(double unitsConsumed) {
        this.unitsConsumed = unitsConsumed;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "BillHistory{" +
                "id=" + id +
                ", date='" + date + '\'' +
                ", meterNumber='" + meterNumber + '\'' +
                ", unitsConsumed=" + unitsConsumed +
                ", amount=" + amount +
                '}';
    }
}
