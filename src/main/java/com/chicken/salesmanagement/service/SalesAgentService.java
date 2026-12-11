package com.chicken.salesmanagement.service;

import com.chicken.salesmanagement.model.Breed;
import com.chicken.salesmanagement.model.SalesAgent;
import com.chicken.salesmanagement.model.Stall;
import com.chicken.salesmanagement.repository.BreedRepository;
import com.chicken.salesmanagement.repository.SalesAgentRepository;
import com.chicken.salesmanagement.repository.StallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SalesAgentService {

	@Autowired
	private SalesAgentRepository salesAgentRepository;

	@Autowired
	private BreedRepository breedRepository;

	@Autowired
	private StallRepository stallRepository;

	public String save(SalesAgent salesAgent) {
		salesAgentRepository.save(salesAgent);
		return "Sales agent saved successfully";
	}

	public List<SalesAgent> getAll() {
		return salesAgentRepository.findAll();
	}

	public Optional<SalesAgent> getById(UUID id) {
		return salesAgentRepository.findById(id);
	}

	public String update(UUID id, SalesAgent salesAgent) {
		if (!salesAgentRepository.existsById(id)) {
			return "The sales agent with that id does not exist";
		}
		salesAgent.setId(id);
		salesAgentRepository.save(salesAgent);
		return "Sales agent updated successfully";
	}

	public String delete(UUID id) {
		if (!salesAgentRepository.existsById(id)) {
			return "The sales agent with that id does not exist";
		}
		salesAgentRepository.deleteById(id);
		return "Sales agent deleted successfully";
	}

	@Transactional
	public String addBreed(UUID id, UUID breedId) {
		Optional<SalesAgent> agentOptional = salesAgentRepository.findById(id);
		if (agentOptional.isEmpty()) {
			return "The sales agent with that id does not exist";
		}
		Optional<Breed> breedOptional = breedRepository.findById(breedId);
		if (breedOptional.isEmpty()) {
			return "The breed with that id does not exist";
		}

		SalesAgent agent = agentOptional.get();
		Breed breed = breedOptional.get();

		if (agent.getBreeds() == null) {
			agent.setBreeds(new ArrayList<>());
		}
		for (Breed b : agent.getBreeds()) {
			if (b.getId().equals(breed.getId())) {
				return "The sales agent already has that breed";
			}
		}

		agent.getBreeds().add(breed);
		salesAgentRepository.save(agent);
		return "Breed added to the sales agent successfully";
	}

	@Transactional
	public String changeStall(UUID id, int stallNumber) {
		Optional<SalesAgent> agentOptional = salesAgentRepository.findById(id);
		if (agentOptional.isEmpty()) {
			return "The sales agent with that id does not exist";
		}
		Optional<Stall> stallOptional = stallRepository.findByStallNumber(stallNumber);
		if (stallOptional.isEmpty()) {
			return "The stall with that number does not exist";
		}

		Stall stall = stallOptional.get();
		if (salesAgentRepository.existsByStallId(stall.getId())) {
			return "That stall is already taken by a sales agent";
		}

		SalesAgent agent = agentOptional.get();
		agent.setStall(stall);
		salesAgentRepository.save(agent);
		return "Stall changed successfully";
	}
}