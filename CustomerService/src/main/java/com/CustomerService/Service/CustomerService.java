package com.CustomerService.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CustomerService.Entity.Customer;
import com.CustomerService.repository.CustomerRepo;

@Service
public class CustomerService {
	
	@Autowired
	CustomerRepo customerRepo;

	public List<Customer> getAllCustomers() {
		
		return customerRepo.findAll();
	}

	public Customer addCustomer(Customer customer) {
		
		return customerRepo.save(customer);
	}

	public Customer getCustomerById(Long id) {
		return customerRepo.findById(id).orElseThrow();
	}

}
