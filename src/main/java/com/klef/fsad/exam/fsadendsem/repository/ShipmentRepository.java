package com.klef.fsad.exam.fsadendsem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.klef.fsad.exam.fsadendsem.model.Shipment;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, Integer> 
{
    // JpaRepository provides: save(), findById(), findAll(), deleteById(), etc.
}
