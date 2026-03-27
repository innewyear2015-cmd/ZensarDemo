package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Bus {
	
    private @Id
    @GeneratedValue Long id;
    
	String busNO;
	String color;
	int capacity;
	
	@ManyToOne(fetch = FetchType.LAZY) // Many books to one library
    @JoinColumn(name = "route_id", nullable = false) // Forei
	Route route;

}
