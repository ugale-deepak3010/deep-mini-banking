package com.CustomerService.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.CustomerService.Entity.Customer;


@Repository
public interface CustomerRepo extends JpaRepository<Customer, Long> {
	
	Optional<Customer>  findByEmail(String email);
	Optional<Customer> findByPhone(String phone);
	

}
