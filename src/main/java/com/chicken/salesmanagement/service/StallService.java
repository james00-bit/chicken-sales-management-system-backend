package com.chicken.salesmanagement.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chicken.salesmanagement.model.Stall;
import com.chicken.salesmanagement.repository.StallRepository;

@Service
public class StallService {

	@Autowired
	private StallRepository stallRepository;

	public String save(Stall stall) {
		stallRepository.save(stall);
		return "Stall saved successfully";
	}

	public List<Stall> getAll() {
		return stallRepository.findAll();
	}
	
	public List<Stall> getFree() {
		return stallRepository.findFreeStalls();
	}

	public Optional<Stall> getById(UUID id) {
		return stallRepository.findById(id);
	}

	public String update(UUID id, Stall stall) {
		if (!stallRepository.existsById(id)) {
			return "The stall with that id does not exist";
		}
		stall.setId(id);
		stallRepository.save(stall);
		return "Stall updated successfully";
	}

	public String delete(UUID id) {
		if (!stallRepository.existsById(id)) {
			return "The stall with that id does not exist";
		}
		stallRepository.deleteById(id);
		return "Stall deleted successfully";
		
	}
}