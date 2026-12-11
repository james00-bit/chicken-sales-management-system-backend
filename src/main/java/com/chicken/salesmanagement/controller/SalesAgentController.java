package com.chicken.salesmanagement.controller;

import com.chicken.salesmanagement.model.SalesAgent;
import com.chicken.salesmanagement.service.SalesAgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/sales-agents")
public class SalesAgentController {

	@Autowired
	private SalesAgentService salesAgentService;

	@PostMapping("/save")
	public ResponseEntity<String> save(@RequestBody SalesAgent salesAgent) {
		String message = salesAgentService.save(salesAgent);
		return new ResponseEntity<>(message, HttpStatus.CREATED);
	}

	@GetMapping("/all")
	public List<SalesAgent> getAll() {
		return salesAgentService.getAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Object> getById(@PathVariable UUID id) {
		Optional<SalesAgent> salesAgent = salesAgentService.getById(id);
		if (salesAgent.isPresent()) {
			return new ResponseEntity<>(salesAgent.get(), HttpStatus.OK);
		} else {
			return new ResponseEntity<>("The sales agent with that id does not exist", HttpStatus.NOT_FOUND);
		}
	}

	@PutMapping("/{id}/breeds/{breedId}")
	public ResponseEntity<String> addBreed(@PathVariable UUID id, @PathVariable UUID breedId) {
		String message = salesAgentService.addBreed(id, breedId);
		if (message.contains("does not exist")) {
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} else if (message.contains("already")) {
			return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
		} else {
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
	}

	@PatchMapping("/{id}/stall")
	public ResponseEntity<String> changeStall(@PathVariable UUID id, @RequestParam int stallNumber) {
		String message = salesAgentService.changeStall(id, stallNumber);
		if (message.contains("does not exist")) {
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} else if (message.contains("already")) {
			return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
		} else {
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody SalesAgent salesAgent) {
		String message = salesAgentService.update(id, salesAgent);
		if (message.contains("does not exist")) {
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable UUID id) {
		String message = salesAgentService.delete(id);
		if (message.contains("does not exist")) {
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
		
	}
}