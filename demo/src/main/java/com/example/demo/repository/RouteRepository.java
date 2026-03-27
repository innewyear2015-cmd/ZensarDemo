package com.example.demo.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.model.Route;

@Repository // Indicates the data access layer component
public interface RouteRepository extends JpaRepository<Route, Long> {
}
