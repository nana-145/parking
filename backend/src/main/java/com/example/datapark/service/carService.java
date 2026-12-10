package com.example.datapark.service;

import com.example.datapark.model.Car;
import com.example.datapark.rep.CarRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class carService {
    private final CarRepository carRepository;

    public carService(CarRepository carRepository){
        this.carRepository=carRepository;
    }

    public List<Car> getAll(){
        return carRepository.findAll();
    }

    public Car add(Car car){
        return carRepository.save(car);
    }

    public void delete(Long id) {
        carRepository.deleteById(id);
    }
}

