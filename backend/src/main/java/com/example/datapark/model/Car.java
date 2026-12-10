package com.example.datapark.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cars")
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_car")
    private Long idCar;

    @Column(name = "stamp")
    private String stamp;

    @Column(name = "color")
    private String color;

    @Column(name = "number_car")
    private String numberCar;

    @Column(name = "id_owner", insertable = false, updatable = false)
    private Long idOwner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_owner", referencedColumnName = "id_owner")
    @JsonBackReference // назад к владельцу не идём — здесь разрывается петля
    private CarOwner owner;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_car")
    private final List<ParkingPayment> payments = new ArrayList<>();

    public Car() {}
    public Car(String stamp, String color, String numberCar) {
        this.stamp = stamp;
        this.color = color;
        this.numberCar = numberCar;
    }

    // Геттеры и сеттеры
    public Long getIdCar() {return idCar;}
    public void setIdCar(Long idCar) {this.idCar = idCar;}

    public String getStamp() {
        return stamp;
    }
    public void setStamp(String stamp) {
        this.stamp = stamp;
    }

    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    public String getNumberCar() {
        return numberCar;
    }
    public void setNumberCar(String numberCar) {
        this.numberCar = numberCar;
    }

    public CarOwner getOwner() { return owner; }
    public void setOwner(CarOwner owner) { this.owner = owner; }

    public Long getIdOwner() { return idOwner; }

    public List<ParkingPayment> getPayments() {return payments;}

    public void addPay(ParkingPayment parkingPayment) {
        payments.add(parkingPayment);
        parkingPayment.setCar(this);
    }

    public void removePay(ParkingPayment parkingPayment) {
        payments.remove(parkingPayment);
        parkingPayment.setCar(null);
    }
}
