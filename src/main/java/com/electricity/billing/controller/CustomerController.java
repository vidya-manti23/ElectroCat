package com.electricity.billing.controller;

import com.electricity.billing.model.Customer;
import com.electricity.billing.repository.CustomerRepository;
import com.electricity.billing.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	//Manages operations related to customers.

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CustomerRepository customerRepository;

    @PostMapping
    public ResponseEntity<?> addCustomer(@RequestBody Customer customer) {
        if (customerRepository.findByMeterNumber(customer.getMeterNumber()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Customer with this meter number already exists");
        }
        Customer savedCustomer = customerRepository.save(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomer);
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @DeleteMapping("/{meterNumber}")
    public ResponseEntity<Void> deleteCustomerByMeterNumber(@PathVariable String meterNumber) {
        Optional<Customer> customer = customerRepository.findByMeterNumber(meterNumber);
        if (customer.isPresent()) {
            customerRepository.delete(customer.get());
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
