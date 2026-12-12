package com.chicken.salesmanagement.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chicken.salesmanagement.model.SaleRecord;

public interface SaleRecordRepository extends JpaRepository<SaleRecord, UUID> {

	boolean existsByChickenOrderId(UUID chickenOrderId);

	List<SaleRecord> findByChickenOrderCustomerPhone(String phone);
}
