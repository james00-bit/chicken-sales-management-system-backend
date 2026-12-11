package com.chicken.salesmanagement.controller;

import com.chicken.salesmanagement.model.Breed;
import com.chicken.salesmanagement.service.BreedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/breeds")
public class BreedController {

	@Autowired
	private BreedService breedService;

	@PostMapping("/save")
	public ResponseEntity<String> save(@RequestBody Breed breed) {
		String message = breedService.save(breed);
		return new ResponseEntity<>(message, HttpStatus.CREATED);
	}

	@GetMapping("/all")
	public List<Breed> getAll() {
		return breedService.getAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Object> getById(@PathVariable UUID id) {
		Optional<Breed> breed = breedService.getById(id);
		if (breed.isPresent()) {
			return new ResponseEntity<>(breed.get(), HttpStatus.OK);
		} else {
			return new ResponseEntity<>("The breed with that id does not exist", HttpStatus.NOT_FOUND);
		}
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody Breed breed) {
		String message = breedService.update(id, breed);
		if (message.contains("does not exist")) {
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable UUID id) {
		String message = breedService.delete(id);
		if (message.contains("does not exist")) {
			return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
		} else {
			return new ResponseEntity<>(message, HttpStatus.OK);
		}
	}
}