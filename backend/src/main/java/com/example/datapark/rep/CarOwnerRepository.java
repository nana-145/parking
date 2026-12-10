package com.example.datapark.rep;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.datapark.model.CarOwner;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarOwnerRepository extends JpaRepository<CarOwner, Long>{
    List<CarOwner> findAll();
    }


