package com.chicken.salesmanagement.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chicken.salesmanagement.model.ChickenOrder;
import com.chicken.salesmanagement.model.OrderStatus;

public interface ChickenOrderRepository extends JpaRepository<ChickenOrder, UUID> {

	List<ChickenOrder> findByStatus(OrderStatus status);
}