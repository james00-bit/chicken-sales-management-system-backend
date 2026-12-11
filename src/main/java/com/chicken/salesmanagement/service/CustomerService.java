package com.chicken.salesmanagement.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chicken.salesmanagement.model.Customer;
import com.chicken.salesmanagement.repository.CustomerRepository;

@Service
public class CustomerService {

	@Autowired
	private CustomerRepository customerRepository;

	public String save(Customer customer) {
		customerRepository.save(customer);
		return "Customer saved successfully";
	}

	public List<Customer> getByLastName(String lastName) {
		return customerRepository.findByLastNameIgnoreCase(lastName);
	}
	public List<Customer> getAll() {
		return customerRepository.findAll();
	}

	public Optional<Customer> getById(UUID id) {
		return customerRepository.findById(id);
	}

	public String update(UUID id, Customer customer) {
		if (!customerRepository.existsById(id)) {
			return "The customer with that id does not exist";
		}
		customer.setId(id);
		customerRepository.save(customer);
		return "Customer updated successfully";
	}

	public String delete(UUID id) {
		if (!customerRepository.existsById(id)) {
			return "The customer with that id does not exist";
		}
		customerRepository.deleteById(id);
		return "Customer deleted successfully";
	}
	
	public List<Customer> getOfSalesAgent(UUID salesAgentId) {
		return customerRepository.findCustomersOfSalesAgent(salesAgentId);
	}
}