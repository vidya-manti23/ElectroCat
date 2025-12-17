package com.electricity.billing.controller;

import com.electricity.billing.model.BillHistory;
import com.electricity.billing.model.Customer;
import com.electricity.billing.service.BillingSystem;
import com.electricity.billing.service.ElectricityBillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BillingController {
	//Manages customer registration, billing history, reports, revenue calculation, and bill amount calculation.
    @Autowired
    private BillingSystem billingSystem;

    @Autowired
    private ElectricityBillService electricityBillService;

    @PostMapping("/customer")
    public void addCustomer(@RequestBody Customer customer) {
        billingSystem.addCustomer(customer);
    }

    @PostMapping("/bill")
    public void recordBill(@RequestBody BillHistory billHistory) {
        billingSystem.recordBill(billHistory);
    }

    @GetMapping("/report")
    public List<BillHistory> generateReport() {
        return billingSystem.generateReport();
    }

    @GetMapping("/revenue")
    public double calculateTotalRevenue() {
        return billingSystem.calculateTotalRevenue();
    }

    @GetMapping("/bill-amount")
    public double calculateBillAmount(@RequestParam double unitsConsumed, @RequestParam double ratePerUnit) {
        return electricityBillService.calculateBillAmount(unitsConsumed, ratePerUnit);
    }
}
