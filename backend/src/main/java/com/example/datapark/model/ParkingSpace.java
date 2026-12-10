package com.example.datapark.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "parking_space")
public class ParkingSpace {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_space")
    private Long idSpace;

    @Column(name = "location_status")
    private String locationStatus;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "id_space")
    private final List<ParkingPayment> pay = new ArrayList<>();

    public ParkingSpace() {}
    public ParkingSpace(String locationStatus) {
        this.locationStatus = locationStatus;
    }

    // Геттеры и сеттеры
    public Long getIdSpace() {
        return idSpace;
    }

    public void setIdSpace(Long idSpace) {
        this.idSpace = idSpace;
    }

    public String getLocationStatus() {
        return locationStatus;
    }
    public void setLocationStatus(String locationStatus) {
        this.locationStatus = locationStatus;
    }

    public List<ParkingPayment> getPay() { return pay; }

    public void addParkingPayment(ParkingPayment parkingPayment) {
        pay.add(parkingPayment);
        parkingPayment.setSpace(this);
    }

    public void removeParkingPayment(ParkingPayment parkingPayment) {
        pay.remove(parkingPayment);
        parkingPayment.setSpace(null);
    }
}
