package com.chicken.salesmanagement.service;

import com.chicken.salesmanagement.model.ChickenOrder;
import com.chicken.salesmanagement.model.OrderStatus;
import com.chicken.salesmanagement.repository.ChickenOrderRepository;
import com.chicken.salesmanagement.repository.SaleRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class ChickenOrderService {

	@Autowired
	private ChickenOrderRepository chickenOrderRepository;

	@Autowired
	private SaleRecordRepository saleRecordRepository;

	public String save(ChickenOrder chickenOrder) {
		if (chickenOrder.getOrderDate() != null && chickenOrder.getOrderDate().isBefore(LocalDate.now())) {
			return "Chicken order date cannot be in the past";
		}
		if (chickenOrder.getSalesAgent() != null && chickenOrderRepository.existsBySalesAgentIdAndOrderDate(
				chickenOrder.getSalesAgent().getId(), chickenOrder.getOrderDate())) {
			return "Sales agent already serves an order on that date";
		}
		chickenOrder.setStatus(OrderStatus.PLACED);
		chickenOrderRepository.save(chickenOrder);
		return "Chicken order saved successfully";
	}

	public List<ChickenOrder> getAll() {
		return chickenOrderRepository.findAll();
	}

	public Optional<ChickenOrder> getById(UUID id) {
		return chickenOrderRepository.findById(id);
	}

	public List<ChickenOrder> getBetween(LocalDate start, LocalDate end) {
		return chickenOrderRepository.findByOrderDateBetween(start, end);
	}

	public Map<OrderStatus, Long> getStatsByStatus() {
		Map<OrderStatus, Long> stats = new LinkedHashMap<>();
		for (OrderStatus s : OrderStatus.values()) {
			stats.put(s, chickenOrderRepository.countByStatus(s));
		}
		return stats;
	}

	public List<ChickenOrder> getByStatus(OrderStatus status) {
		return chickenOrderRepository.findByStatus(status);
	}

	public String changeStatus(UUID id, OrderStatus newStatus) {
		Optional<ChickenOrder> found = chickenOrderRepository.findById(id);
		if (found.isEmpty()) {
			return "The chicken order with that id does not exist";
		}
		ChickenOrder chickenOrder = found.get();
		OrderStatus current = chickenOrder.getStatus();
		boolean allowed =
				(current == OrderStatus.PLACED && (newStatus == OrderStatus.PAID || newStatus == OrderStatus.CANCELLED))
				|| (current == OrderStatus.PAID && (newStatus == OrderStatus.DELIVERED || newStatus == OrderStatus.CANCELLED));
		if (!allowed) {
			return "The status cannot change from " + current + " to " + newStatus;
		}
		chickenOrder.setStatus(newStatus);
		chickenOrderRepository.save(chickenOrder);
		return "Status changed successfully";
	}

	public String update(UUID id, ChickenOrder chickenOrder) {
		if (!chickenOrderRepository.existsById(id)) {
			return "The chicken order with that id does not exist";
		}
		chickenOrder.setId(id);
		chickenOrderRepository.save(chickenOrder);
		return "Chicken order updated successfully";
	}

	public String delete(UUID id) {
		if (!chickenOrderRepository.existsById(id)) {
			return "The chicken order with that id does not exist";
		}
		if (saleRecordRepository.existsByChickenOrderId(id)) {
			return "That chicken order has sale records, delete them first";
		}
		chickenOrderRepository.deleteById(id);
		return "Chicken order deleted successfully";
	}
}
