package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    public Customer addCustomer(Customer customer) {
        return customerRepo.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepo.findById(id).orElse(null);
    }

    public Customer updateCustomer(Long id, Customer customer) {
        customer.setCustomerId(id);
        return customerRepo.save(customer);
    }

    public Page<Customer> getCustomersWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("customerId"));
        return customerRepo.findAll(pageable);
    }

    public Customer getCustomerByEmail(String email) {
        return customerRepo.findByEmail(email).orElse(null);
    }

    public List<Customer> getCustomersByCreditScore(Double score) {
        return customerRepo.findByCreditScoreGreaterThanEqual(score);
    }
}
