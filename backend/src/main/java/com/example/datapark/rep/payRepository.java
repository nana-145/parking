package com.example.datapark.rep;

import com.example.datapark.model.ParkingPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface payRepository extends JpaRepository<ParkingPayment, Long>{
    List<ParkingPayment> findAll();
}
