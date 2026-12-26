package com.CustomerService.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CustomerService.Entity.Customer;
import com.CustomerService.Service.CustomerService;

import jakarta.validation.Valid;


/*
Bas itna chahiye:

Customer create karna: naam, email, phone, address
Customer ko ID se dekhna
Saare customers list karna
Email aur phone unique rakhna
KYC status: PENDING / VERIFIED
Swagger se test, Actuator se health check
Create aur duplicate-email ke tests

Account ya balance ki details CustomerService me mat rakhna.
 */
@RequestMapping("api/v1/customers")
@RestController
public class CustomerController {
	
	@Autowired
	CustomerService customerService;
	
	
	@GetMapping
	public List<Customer> getAllCustomers() {
		return customerService.getAllCustomers();
	}
	
	@GetMapping("{id}")
	public Customer getCustomerById(@PathVariable Long id) {
		return customerService.getCustomerById(id);
	}
	
	@PostMapping
	public Customer addCustomer(@Valid @RequestBody Customer customer) {
		
		return customerService.addCustomer(customer);
	}
	
	
	
	

}
