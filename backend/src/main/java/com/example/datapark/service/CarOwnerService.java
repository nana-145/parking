package com.example.datapark.service;

import com.example.datapark.rep.CarOwnerRepository;
import com.example.datapark.model.CarOwner;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarOwnerService {
    private final CarOwnerRepository Repository;

    public CarOwnerService(CarOwnerRepository Repository){
        this.Repository = Repository;
    }

    public List<CarOwner> getAll(){
        return Repository.findAll();
    }

    public CarOwner add(CarOwner owner){
        return Repository.save(owner);
    }

    public void delete(Long id) {
        Repository.deleteById(id);
    }
}
