package com.example.datapark;

import com.example.datapark.model.CarOwner;
import com.example.datapark.model.Car;
import com.example.datapark.model.ParkingSpace;
import com.example.datapark.model.ParkingPayment;
import com.example.datapark.service.CarOwnerService;
import com.example.datapark.service.carService;
import com.example.datapark.service.spaceService;
import com.example.datapark.service.payService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/parking")
public class CarController {
    private final CarOwnerService service;
    private final carService carService;
    private final spaceService spaceService;
    private final payService payService;

    public CarController(CarOwnerService service, carService carService, spaceService spaceService, payService payService) {
        this.service = service;
        this.carService = carService;
        this.spaceService = spaceService;
        this.payService = payService;
    }

    @GetMapping("/carowner")
    public List<CarOwner> getAll() {
        return service.getAll();
    }

    @GetMapping("/cars")
    public List<Car> getAllCar() {
        return carService.getAll();
    }

    @GetMapping("/space")
    public List<ParkingSpace> getAllSpace() {
        return spaceService.getAll();
    }

    @GetMapping("/parkingpay")
    public List<ParkingPayment> getAllPay() {
        return payService.getAll();
    }

    @PostMapping("/cars")
    public Car addCar(@RequestBody Car car) {
        return carService.add(car);
    }

    @PostMapping("/carowner")
    public CarOwner addOwner(@RequestBody CarOwner owner) {
        return service.add(owner);
    }

    @PostMapping("/space")
    public ParkingSpace addSpace(@RequestBody ParkingSpace space) {
        return spaceService.add(space);
    }

    @PostMapping("/parkingpay")
    public ParkingPayment addPayment(@RequestBody ParkingPayment payment) {
        return payService.add(payment);
    }

    @DeleteMapping("/carowner/{id}")
    public org.springframework.http.ResponseEntity<Void> deleteOwner(@PathVariable Long id) {
        service.delete(id);
        return org.springframework.http.ResponseEntity.noContent().build();
    }

    @DeleteMapping("/cars/{id}")
    public org.springframework.http.ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        carService.delete(id);
        return org.springframework.http.ResponseEntity.noContent().build();
    }

    @DeleteMapping("/space/{id}")
    public org.springframework.http.ResponseEntity<Void> deleteSpace(@PathVariable Long id) {
        spaceService.delete(id);
        return org.springframework.http.ResponseEntity.noContent().build();
    }

    @DeleteMapping("/parkingpay/{id}")
    public org.springframework.http.ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        payService.delete(id);
        return org.springframework.http.ResponseEntity.noContent().build();
    }
}
