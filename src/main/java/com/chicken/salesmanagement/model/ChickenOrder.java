package com.chicken.salesmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "chicken_order")
public class ChickenOrder {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	private LocalDate orderDate;

	@Enumerated(EnumType.STRING)
	private OrderStatus status;

	private int chickens;

	private double totalPrice;

	@ManyToOne
	@JoinColumn(name = "customer_id")
	private Customer customer;

	@ManyToOne
	@JoinColumn(name = "sales_agent_id")
	private SalesAgent salesAgent;

	public UUID getId() { 
        return id;
     }
	public void setId(UUID id) {
         this.id = id;
         }

	public LocalDate getOrderDate() {
         return orderDate;
         }
	public void setOrderDate(LocalDate orderDate) { 
        this.orderDate = orderDate;
     }

	public OrderStatus getStatus() {
         return status;
         }
	public void setStatus(OrderStatus status) { 
        this.status = status;
     }

	public int getChickens() {
         return chickens;
         }
	public void setChickens(int chickens) { 
        this.chickens = chickens;
     }

	public double getTotalPrice() { 
        return totalPrice;
     }
	public void setTotalPrice(double totalPrice) { 
        this.totalPrice = totalPrice; 
    }

	public Customer getCustomer() { 
        return customer;

     }
	public void setCustomer(Customer customer) {
         this.customer = customer; 
        }

	public SalesAgent getSalesAgent() {
         return salesAgent;
         }
	public void setSalesAgent(SalesAgent salesAgent) { 
        this.salesAgent = salesAgent;
     }
}