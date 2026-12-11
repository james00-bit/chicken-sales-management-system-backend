package com.chicken.salesmanagement.service;

import com.chicken.salesmanagement.model.Breed;
import com.chicken.salesmanagement.repository.BreedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BreedService {

    @Autowired
    private BreedRepository breedRepository;

    public String save(Breed breed) {
        breedRepository.save(breed);
        return "Breed saved successfully";
    }

    public List<Breed> getAll() {
        return breedRepository.findAll();
    }

    public Optional<Breed> getById(UUID id) {
        return breedRepository.findById(id);
    }

    public String update(UUID id, Breed breed) {
        if (!breedRepository.existsById(id)) {
            return "The breed with that id does not exist";
        }

        breed.setId(id);
        breedRepository.save(breed);
        return "Breed updated successfully";
    }

    public String delete(UUID id) {
        if (!breedRepository.existsById(id)) {
            return "The breed with that id does not exist";
        }

        breedRepository.deleteById(id);
        return "Breed deleted successfully";
    }
}