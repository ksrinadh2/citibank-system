package com.sri.citibanksystem.service;

import com.sri.citibanksystem.model.Customer;
import com.sri.citibanksystem.repository.CustomerRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer createCustomer(Customer customer) {
        return repository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomerById(Long id) {
        Optional<Customer> opt = repository.findById(id);
        return opt.orElse(null);
    }
}