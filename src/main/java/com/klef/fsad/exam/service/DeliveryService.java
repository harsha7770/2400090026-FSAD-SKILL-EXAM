package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository repository;

    public Delivery addDelivery(Delivery delivery) {
        if (delivery.getDeliveryId() == null) {
            throw new IllegalArgumentException("Delivery ID must be provided manually and cannot be null");
        }
        return repository.save(delivery);
    }

    public boolean deleteDeliveryById(Long deliveryId) {
        Optional<Delivery> delivery = repository.findById(deliveryId);
        if (delivery.isPresent()) {
            repository.deleteById(deliveryId);
            return true;
        }
        return false;
    }
}
