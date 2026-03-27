package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.model.Bus;
import com.example.demo.model.Route;
import com.example.demo.repository.BusRepository;
import com.example.demo.repository.RouteRepository;



@Service
public class TransportService {
	
	@Autowired
	RouteRepository  routeRepository;
	
	@Autowired
	BusRepository  busRepository;
	
	  public Route createRoute(Route newRoute) {
	        // Logic to save the new Transport 
	        // Return the saved Transport and an appropriate HTTP status (e.g., 201 Created)
		  return routeRepository.save(newRoute);
	    }
	  
	  public Bus createBus(Bus newBus) {
	        // Logic to save the new Transport 
	        // Return the saved Transport and an appropriate HTTP status (e.g., 201 Created)
		  return busRepository.save(newBus);
	    }
	  
	  public List<Bus> getBusListRouteById(Long routeId ) {
		  return busRepository.findBusListRouteById(routeId);
	    }	  
	  
	  
	  public Optional<Route> getBusRouteByRouteId(Long  routeId) {
		  return routeRepository.findById(routeId);
	  }
	  
	  public boolean removeRouteById(Long  routeId) {
		  
	       // Check if the route with the given ID exists
	        if (routeRepository.existsById(routeId)) {
	        	routeRepository.deleteById(routeId);
	            return true; // Deletion successful
	        }
	        return false; 
	  }
}
