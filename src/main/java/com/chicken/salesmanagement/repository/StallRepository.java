package com.chicken.salesmanagement.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.chicken.salesmanagement.model.Stall;

public interface StallRepository extends JpaRepository<Stall, UUID> {

	@Query("SELECT s FROM Stall s WHERE s.id NOT IN (SELECT a.stall.id FROM SalesAgent a WHERE a.stall IS NOT NULL)")
	List<Stall> findFreeStalls();

	Optional<Stall> findByStallNumber(int stallNumber);
}