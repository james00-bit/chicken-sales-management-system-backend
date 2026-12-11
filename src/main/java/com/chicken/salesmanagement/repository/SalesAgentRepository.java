package com.chicken.salesmanagement.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chicken.salesmanagement.model.SalesAgent;

public interface SalesAgentRepository extends JpaRepository<SalesAgent, UUID> {

	boolean existsByStallId(UUID stallId);
}