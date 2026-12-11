package com.chicken.salesmanagement.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chicken.salesmanagement.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
	List<Customer> findByLastNameIgnoreCase(String lastName);

	@Query("SELECT DISTINCT o.customer FROM ChickenOrder o WHERE o.salesAgent.id = :salesAgentId")
	List<Customer> findCustomersOfSalesAgent(@Param("salesAgentId") UUID salesAgentId);
}