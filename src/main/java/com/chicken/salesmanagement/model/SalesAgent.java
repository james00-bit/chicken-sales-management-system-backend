package com.chicken.salesmanagement.model;

import jakarta.persistence.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "sales_agent")
public class SalesAgent {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	private String firstName;

	private String lastName;

	private String phone;

	@ManyToOne
	@JoinColumn(name = "stall_id")
	private Stall stall;

	@ManyToMany
	@JoinTable(
		name = "sales_agent_breed",
		joinColumns = @JoinColumn(name = "sales_agent_id"),
		inverseJoinColumns = @JoinColumn(name = "breed_id"))
	private List<Breed> breeds;

	public UUID getId() { 
        return id;
     }
	public void setId(UUID id) {
         this.id = id; 
        }

	public String getFirstName() { 
        return firstName;

     }
	public void setFirstName(String firstName) {
         this.firstName = firstName;
         }

	public String getLastName() { 
        return lastName;
     }
	public void setLastName(String lastName) {
         this.lastName = lastName; 
        }

	public String getPhone() { return phone; }
	public void setPhone(String phone) { 
        this.phone = phone; 
    }

	public Stall getStall() { 
        return stall; 

    }
	public void setStall(Stall stall) { 
        this.stall = stall;

     }

	public List<Breed> getBreeds() { return breeds; }
	public void setBreeds(List<Breed> breeds) { 
        this.breeds = breeds; 
    }
}