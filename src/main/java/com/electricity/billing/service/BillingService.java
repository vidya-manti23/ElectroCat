package com.electricity.billing.service;

import com.electricity.billing.model.Bill;
import com.electricity.billing.repository.BillingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillingService {

    @Autowired
    private BillingRepository billingRepository;

    public Bill createBill(Bill bill) {
        // Implement any additional business logic here if needed
        return billingRepository.save(bill);
    }

    public List<Bill> getAllBills() {
        return billingRepository.findAll();
    }
}
