package com.electricity.billing.controller;

import com.electricity.billing.model.Bill;
import com.electricity.billing.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
public class BillController {
	//creation and retrieval of bills
    @Autowired
    private BillingService billingService;

    @PostMapping
    public Bill addBill(@RequestBody Bill bill) {
        return billingService.createBill(bill);
    }

    @GetMapping
    public List<Bill> getAllBills() {
        return billingService.getAllBills();
    }
}
