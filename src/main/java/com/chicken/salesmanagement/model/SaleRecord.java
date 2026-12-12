package com.chicken.salesmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "sale_record")
public class SaleRecord {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	private String breedName;

	private String remarks;

	private int quantity;

	private LocalDate saleDate;

	@ManyToOne
	@JoinColumn(name = "chicken_order_id")
	private ChickenOrder chickenOrder;

	public UUID getId() { return id; }
	public void setId(UUID id) { this.id = id; }

	public String getBreedName() { return breedName; }
	public void setBreedName(String breedName) { this.breedName = breedName; }

	public String getRemarks() { return remarks; }
	public void setRemarks(String remarks) { this.remarks = remarks; }

	public int getQuantity() { return quantity; }
	public void setQuantity(int quantity) { this.quantity = quantity; }

	public LocalDate getSaleDate() { return saleDate; }
	public void setSaleDate(LocalDate saleDate) { this.saleDate = saleDate; }

	public ChickenOrder getChickenOrder() { return chickenOrder; }
	public void setChickenOrder(ChickenOrder chickenOrder) { this.chickenOrder = chickenOrder; }
}
