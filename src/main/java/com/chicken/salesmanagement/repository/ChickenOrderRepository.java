package com.chicken.salesmanagement.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chicken.salesmanagement.model.ChickenOrder;
import com.chicken.salesmanagement.model.OrderStatus;

public interface ChickenOrderRepository extends JpaRepository<ChickenOrder, UUID> {

	List<ChickenOrder> findByStatus(OrderStatus status);

	boolean existsBySalesAgentIdAndOrderDate(UUID salesAgentId, LocalDate orderDate);

	List<ChickenOrder> findByOrderDateBetween(LocalDate start, LocalDate end);

	long countByStatus(OrderStatus status);
}
