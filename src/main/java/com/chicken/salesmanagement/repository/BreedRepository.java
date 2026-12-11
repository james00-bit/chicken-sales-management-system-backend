
package com.chicken.salesmanagement.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chicken.salesmanagement.model.Breed;

@Repository
public interface BreedRepository extends JpaRepository<Breed, UUID> {
}