package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.demo.model.Bus;

@Repository // Indicates the data access layer component
public interface BusRepository extends JpaRepository<Bus, Long> {
	
 
	
	@Query("SELECT b FROM Bus b WHERE b.route.id = :routeId")
    List<Bus> findBusListRouteById(@Param("routeId") Long routeId);
	
}