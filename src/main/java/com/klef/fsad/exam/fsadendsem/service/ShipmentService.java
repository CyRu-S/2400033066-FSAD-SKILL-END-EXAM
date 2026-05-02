package com.klef.fsad.exam.fsadendsem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.fsadendsem.model.Shipment;
import com.klef.fsad.exam.fsadendsem.repository.ShipmentRepository;

@Service
public class ShipmentService 
{
    @Autowired
    private ShipmentRepository repo;

    /**
     * Add a new Shipment.
     * The shipmentId MUST be set by the caller (manual ID, no auto-generation).
     * Throws IllegalArgumentException if shipmentId is 0 / not provided.
     */
    public String addShipment(Shipment s) 
    {
        if (s.getShipmentId() == 0) 
        {
            throw new IllegalArgumentException("Shipment ID must be provided manually and cannot be zero or null.");
        }
        if (repo.existsById(s.getShipmentId())) 
        {
            throw new IllegalArgumentException("Shipment with ID " + s.getShipmentId() + " already exists.");
        }
        repo.save(s);
        return "Shipment added successfully with ID: " + s.getShipmentId();
    }

    /**
     * Update an existing Shipment by ID (PUT).
     * Only updatable fields: name, date, status, source, destination, weight.
     */
    public String updateShipment(int id, Shipment s) 
    {
        Shipment existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Shipment not found with ID: " + id));

        existing.setName(s.getName());
        existing.setDate(s.getDate());
        existing.setStatus(s.getStatus());
        existing.setSource(s.getSource());
        existing.setDestination(s.getDestination());
        existing.setWeight(s.getWeight());

        repo.save(existing);
        return "Shipment updated successfully for ID: " + id;
    }
}
