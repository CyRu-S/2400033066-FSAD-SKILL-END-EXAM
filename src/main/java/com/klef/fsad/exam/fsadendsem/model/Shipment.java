package com.klef.fsad.exam.fsadendsem.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "shipment")
public class Shipment 
{
    @Id
    @Column(name = "shipment_id", nullable = false)
    private int shipmentId; // Manual ID — must be provided by user, NOT auto-generated

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "shipment_date")
    private String date;

    @Column(name = "status")
    private String status;

    @Column(name = "source")
    private String source;

    @Column(name = "destination")
    private String destination;

    @Column(name = "weight")
    private double weight;

    // ── Getters & Setters ──────────────────────────────────────────────────────

    public int getShipmentId() { return shipmentId; }
    public void setShipmentId(int shipmentId) { this.shipmentId = shipmentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
}
