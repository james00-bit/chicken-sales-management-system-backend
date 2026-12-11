package com.chicken.salesmanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "breed")
public class Breed {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	private String name;

	@ManyToMany(mappedBy = "breeds")
	@JsonIgnore
	private List<SalesAgent> salesAgents;

	public UUID getId() { return id; }
	public void setId(UUID id) { this.id = id; }

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public List<SalesAgent> getSalesAgents() { return salesAgents; }
	public void setSalesAgents(List<SalesAgent> salesAgents) { this.salesAgents = salesAgents; }
}
