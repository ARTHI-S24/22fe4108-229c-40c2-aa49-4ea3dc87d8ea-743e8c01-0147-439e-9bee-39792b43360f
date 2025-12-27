package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Customer;
import com.examly.springapp.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @PostMapping
    public ResponseEntity<Customer> addCustomer(@RequestBody(required = false) Customer customer) {
        if (customer == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(service.addCustomer(customer), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(service.getAllCustomers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        Customer customer = service.getCustomerById(id);
        return customer == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(customer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {
        return ResponseEntity.ok(service.updateCustomer(id, customer));
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id) {}

    @GetMapping("/page/{page}/{size}")
    public Page<Customer> getCustomersPaginated(@PathVariable int page, @PathVariable int size) {
        return service.getCustomersWithPagination(page, size);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getCustomerByEmail(@PathVariable String email) {
        Customer customer = service.getCustomerByEmail(email);
        if (customer == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Customer not found with email: " + email);
        }
        return ResponseEntity.ok(customer);
    }

 @GetMapping("/creditScore/{score}")
 public ResponseEntity<?> getCustomersByCreditScore(@PathVariable Double score) {
 List<Customer> customers = service.getCustomersByCreditScore(score);
 if (customers.isEmpty()) {
 return ResponseEntity.status(HttpStatus.NOT_FOUND)
 .body("No customers found with credit score >= " + score);
 }
 return ResponseEntity.ok(customers);
 }
}