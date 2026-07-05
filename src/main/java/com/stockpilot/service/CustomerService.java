package com.stockpilot.service;

import com.stockpilot.model.Customer;
import com.stockpilot.repository.CustomerRepository;

import java.util.List;
import java.util.Optional;

public class CustomerService {

    private final CustomerRepository repository = new CustomerRepository();

    public void addCustomer(Customer customer) {
        repository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Optional<Customer> getCustomerById(int id) {
        return repository.findById(id);
    }

    public void updateCustomer(Customer customer) {
        repository.update(customer);
    }

    public boolean deleteCustomer(int id) {
        return repository.deleteById(id);
    }
}