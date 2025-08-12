package com.github;

import java.util.HashSet;
import java.util.Set;

public class CustomersRepository {
    private Set<String> customerNames = new HashSet<>();

    public boolean contains(String customerName) {
        return customerNames.contains(customerName);
    }

    public void persist(Customer customer) {
        customerNames.add(customer.getName());
    }
}