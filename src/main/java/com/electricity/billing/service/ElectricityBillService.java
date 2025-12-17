package com.electricity.billing.service;

import org.springframework.stereotype.Service;

@Service
public class ElectricityBillService {

    public double calculateBillAmount(double unitsConsumed, double ratePerUnit) {
        return unitsConsumed * ratePerUnit;
    }
}
