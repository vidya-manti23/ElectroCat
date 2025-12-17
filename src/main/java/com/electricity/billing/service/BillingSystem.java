package com.electricity.billing.service;

import com.electricity.billing.model.BillHistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

import com.electricity.billing.model.Customer;

import java.util.ArrayList;
import java.util.List;

@Component
public class BillingSystem {

    private List<Customer> customers = new ArrayList<>();
    private List<BillHistory> billHistories = new ArrayList<>();
    
   
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }
    
    public void recordBill(BillHistory billHistory) {
        billHistories.add(billHistory);
    }

    public List<BillHistory> generateReport() {
        return billHistories;
    }
    @GetMapping("/revenue")
    public double calculateTotalRevenue() {
        return billHistories.stream().mapToDouble(BillHistory::getAmount).sum();
    }
    
}
