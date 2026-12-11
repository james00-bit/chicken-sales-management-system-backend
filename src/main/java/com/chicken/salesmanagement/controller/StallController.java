package com.chicken.salesmanagement.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chicken.salesmanagement.model.Stall;
import com.chicken.salesmanagement.service.StallService;

@RestController
@RequestMapping("/api/stalls")
public class StallController {

	@Autowired
	private StallService stallService;

	@PostMapping("/save")
	public ResponseEntity<String> save(@RequestBody Stall stall) {
		String message = stallService.save(stall);
		return new ResponseEntity<>(message, HttpStatus.CREATED);
	}

	@GetMapping("/free")
	public List<Stall> getFree() {
		return stallService.getFree();
	}
	@GetMapping("/all")
	public List<Stall> getAll() {
		return stallService.getAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Object> getById(@PathVariable UUID id) {
		Optional<Stall> stall = stallService.getById(id);
		if (stall.isPresent()) {
			return new ResponseEntity<>(stall.get(), HttpStatus.OK);
		} else {
			return new ResponseEntity<>("The stall with that id does not exist", HttpStatus.NOT_FOUND);
		}
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Stall stall) {
		String message = stallService.update(id, stall);
		if (message.contains("does not exist")) {
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable UUID id) {
		String message = stallService.delete(id);
		if (message.contains("does not exist")) {
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
	}
}