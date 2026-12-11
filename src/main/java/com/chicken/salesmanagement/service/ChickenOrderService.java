package com.chicken.salesmanagement.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chicken.salesmanagement.model.ChickenOrder;
import com.chicken.salesmanagement.model.OrderStatus;
import com.chicken.salesmanagement.repository.ChickenOrderRepository;

@Service
public class ChickenOrderService {

	@Autowired
	private ChickenOrderRepository chickenOrderRepository;

	public String save(ChickenOrder chickenOrder) {
		chickenOrderRepository.save(chickenOrder);
		return "Chicken order saved successfully";
	}

	public List<ChickenOrder> getAll() {
		return chickenOrderRepository.findAll();
	}

	public Optional<ChickenOrder> getById(UUID id) {
		return chickenOrderRepository.findById(id);
	}

	public List<ChickenOrder> getByStatus(OrderStatus status) {
		return chickenOrderRepository.findByStatus(status);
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
		chickenOrderRepository.deleteById(id);
		return "Chicken order deleted successfully";
	}
}