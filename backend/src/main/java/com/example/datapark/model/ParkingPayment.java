package com.example.datapark.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "parking_payment")
public class ParkingPayment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pay")
    private Long idPay;

    @Column(name = "payment")
    private String payment;

    @Column(name = "parking_start")
    private String parkingStart;

    @Column(name = "parking_end")
    private String parkingEnd;

    @Column(name = "id_car", insertable = false, updatable = false)
    private Long idCar;

    @Column(name = "id_space", insertable = false, updatable = false)
    private Long idSpace;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_car", referencedColumnName = "id_car")
    @JsonBackReference("car_payments")
    private Car car;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_space", referencedColumnName = "id_space")
    @JsonBackReference("space_payments")
    private ParkingSpace space;

    public ParkingPayment() {}

    public ParkingPayment(String payment, String parkingStart, String parkingEnd) {
        this.payment = payment;
        this.parkingStart = parkingStart;
        this.parkingEnd = parkingEnd;
    }

    // Геттеры и сеттеры
    public Long getIdPay() { return idPay; }
    public void setIdPay(Long idPay) { this.idPay = idPay; }

    public String getPayment() { return payment; }
    public void setPayment(String payment) { this.payment = payment; }

    public String getParkingStart() { return parkingStart; }
    public void setParkingStart(String parkingStart) { this.parkingStart = parkingStart; }

    public String getParkingEnd() { return parkingEnd; }
    public void setParkingEnd(String parkingEnd) { this.parkingEnd = parkingEnd; }

    public Long getIdCar() { return idCar; }
    public Long getIdSpace() { return idSpace; }

    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }

    public ParkingSpace getSpace() { return space; }
    public void setSpace(ParkingSpace space) { this.space = space; }
}
