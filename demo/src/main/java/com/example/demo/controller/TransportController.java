package com.example.demo.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.service.TransportService;
import com.example.demo.model.Bus;
import com.example.demo.model.Route;

@RestController
public class TransportController {
	
	@Autowired
	TransportService TransportService;
	
    @GetMapping("/transport/route/{routeId}")
    public ResponseEntity<Route> getBusRouteByRouteId(@PathVariable Long routeId)  {
    	
    	Optional<Route> transport =  TransportService.getBusRouteByRouteId(routeId);
    	
    	return transport.map(product -> new ResponseEntity<>(product, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @GetMapping("/transport/bus/search/{routeId}")
    public ResponseEntity<List<Bus>> getBusListRouteById(@PathVariable Long routeId)  {
    	
    	List<Bus>  busList = TransportService.getBusListRouteById(routeId);
    	return new ResponseEntity<>(busList, HttpStatus.OK);
    }
    
    @DeleteMapping("/transport/route/{routeId}")
    public ResponseEntity<Route> removeRouteById(@PathVariable Long routeId)  {
    	
    	 boolean isDeleted = TransportService.removeRouteById(routeId);

         if (isDeleted) {
             return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content
         } else {
             return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404 Not Found
         }
    }
    
    @PostMapping("/transport/route")
    public ResponseEntity<Route> createRoute(@RequestBody Route newRoute) {
    	Route savedTransport =  TransportService.createRoute(newRoute);
    	
    	return ResponseEntity.status(HttpStatus.CREATED).body(savedTransport);
    }
    
    @PostMapping("/transport/bus")
    public ResponseEntity<Bus> createBus(@RequestBody Bus newBus) {
    	Bus savedBus =  TransportService.createBus(newBus);
    	return ResponseEntity.status(HttpStatus.CREATED).body(savedBus);
    }
}
