package com.chicken.salesmanagement.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chicken.salesmanagement.model.ChickenOrder;
import com.chicken.salesmanagement.model.OrderStatus;
import com.chicken.salesmanagement.service.ChickenOrderService;

@RestController
@RequestMapping("/api/chicken-orders")
public class ChickenOrderController {

	@Autowired
	private ChickenOrderService chickenOrderService;

	@PostMapping("/save")
	public ResponseEntity<String> save(@RequestBody ChickenOrder chickenOrder) {
		String message = chickenOrderService.save(chickenOrder);
		if (message.contains("cannot") || message.contains("already")) {
			return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
		} else {
			return new ResponseEntity<>(message, HttpStatus.CREATED);
		}
	}

	@GetMapping("/all")
	public List<ChickenOrder> getAll() {
		return chickenOrderService.getAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Object> getById(@PathVariable UUID id) {
		Optional<ChickenOrder> chickenOrder = chickenOrderService.getById(id);
		if (chickenOrder.isPresent()) {
			return new ResponseEntity<>(chickenOrder.get(), HttpStatus.OK);
		} else {
			return new ResponseEntity<>("The chicken order with that id does not exist", HttpStatus.NOT_FOUND);
		}
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody ChickenOrder chickenOrder) {
		String message = chickenOrderService.update(id, chickenOrder);
		if (message.contains("does not exist")) {
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
	}

	@GetMapping("/between")
	public List<ChickenOrder> getBetween(
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
		return chickenOrderService.getBetween(start, end);
	}

	@GetMapping("/stats/by-status")
	public Map<OrderStatus, Long> getStatsByStatus() {
		return chickenOrderService.getStatsByStatus();
	}

	@GetMapping("/by-status")
	public List<ChickenOrder> getByStatus(@RequestParam OrderStatus status) {
		return chickenOrderService.getByStatus(status);
	}

	@PatchMapping("/{id}/status")
	public ResponseEntity<String> changeStatus(@PathVariable UUID id, @RequestParam OrderStatus status) {
		String message = chickenOrderService.changeStatus(id, status);
		if (message.contains("does not exist")) {
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} else if (message.contains("cannot")) {
			return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
		} else {
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable UUID id) {
		String message = chickenOrderService.delete(id);
		if (message.contains("does not exist")) {
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} else if (message.contains("sale records")) {
			return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
		} else {
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
	}
}
