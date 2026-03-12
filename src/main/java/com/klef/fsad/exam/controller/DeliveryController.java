package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    @Autowired
    private DeliveryService service;

    @PostMapping
    public ResponseEntity<String> addDelivery(@RequestBody Delivery delivery) {
        try {
            service.addDelivery(delivery);
            return new ResponseEntity<>("Delivery added successfully", HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>("Error adding delivery", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{deliveryId}")
    public ResponseEntity<String> deleteDelivery(@PathVariable Long deliveryId) {
        boolean isDeleted = service.deleteDeliveryById(deliveryId);
        if (isDeleted) {
            return new ResponseEntity<>("Delivery deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Delivery not found with ID: " + deliveryId, HttpStatus.NOT_FOUND);
        }
    }
}
