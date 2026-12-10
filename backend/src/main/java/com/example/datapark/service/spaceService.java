package com.example.datapark.service;

import com.example.datapark.model.ParkingSpace;
import com.example.datapark.rep.spaceRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class spaceService {
    private final spaceRepository SpaceRepository;

    public spaceService(spaceRepository SpaceRepository){
        this.SpaceRepository=SpaceRepository;
    }
    public List<ParkingSpace> getAll(){
        return SpaceRepository.findAll();
    }

    public ParkingSpace add(ParkingSpace space){
        return SpaceRepository.save(space);
    }
    public void delete(Long id) {
        SpaceRepository.deleteById(id);
    }

}
