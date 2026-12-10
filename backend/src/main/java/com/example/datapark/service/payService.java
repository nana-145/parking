package com.example.datapark.service;

import com.example.datapark.model.ParkingPayment;
import com.example.datapark.rep.payRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class payService {
    private final payRepository PayRepository;

    public payService(payRepository PayRepository){
        this.PayRepository=PayRepository;
    }
    public List<ParkingPayment> getAll(){
        return PayRepository.findAll();
    }

    public ParkingPayment add(ParkingPayment payment){
        return PayRepository.save(payment);
    }
    public void delete(Long id) {
        PayRepository.deleteById(id);
    }
}

