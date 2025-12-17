package com.electricity.billing.repository;

import com.electricity.billing.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillingRepository extends JpaRepository<Bill, Long> {
    Bill findByMeterNumber(String meterNumber);
    
}
