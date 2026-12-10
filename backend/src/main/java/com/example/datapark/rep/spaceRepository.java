package com.example.datapark.rep;

import com.example.datapark.model.ParkingSpace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface spaceRepository extends JpaRepository<ParkingSpace, Long>{
    List<ParkingSpace> findAll();
}
