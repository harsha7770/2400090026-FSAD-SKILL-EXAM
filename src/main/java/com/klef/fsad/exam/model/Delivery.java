package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

@Entity
public class Delivery {

    @Id
    @Column(nullable = false)
    private Long deliveryId; // Manually assigned primary key

    private String name;
    private String date;
    private String status;
    private String address;

    // Default constructor
    public Delivery() {
    }

    // Parameterized constructor
    public Delivery(Long deliveryId, String name, String date, String status, String address) {
        this.deliveryId = deliveryId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.address = address;
    }

    // Getters and Setters
    public Long getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(Long deliveryId) {
        this.deliveryId = deliveryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
