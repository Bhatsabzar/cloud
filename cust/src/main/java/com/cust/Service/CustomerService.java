package com.cust.Service;


import com.cust.Entity.Customer;
import com.cust.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository repository;

    public Customer createCust(Customer customer){
        return repository.save(customer);
    }
    public Customer getById(long id){
        return repository.findById(id).orElseThrow(()->new RuntimeException("invalid "));
    }
}
