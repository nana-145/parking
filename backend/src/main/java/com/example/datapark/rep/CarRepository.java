package com.example.datapark.rep;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.datapark.model.Car;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long>{
    List<Car> findAll();
}
