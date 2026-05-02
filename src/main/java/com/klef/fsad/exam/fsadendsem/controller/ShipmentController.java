package com.klef.fsad.exam.fsadendsem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.fsadendsem.model.Shipment;
import com.klef.fsad.exam.fsadendsem.service.ShipmentService;

@RestController
@RequestMapping("/shipment")
public class ShipmentController 
{
    @Autowired
    private ShipmentService service;

    /**
     * POST /shipment/add
     * Body (JSON): { "shipmentId": 101, "name": "...", "date": "...", 
     *               "status": "...", "source": "...", "destination": "...", "weight": 5.5 }
     * NOTE: shipmentId MUST be provided — it is NOT auto-generated.
     */
    @PostMapping("/add")
    public ResponseEntity<String> addShipment(@RequestBody Shipment s)
    {
        try 
        {
            String result = service.addShipment(s);
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } 
        catch (IllegalArgumentException e) 
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error adding shipment: " + e.getMessage());
        }
    }

    /**
     * PUT /shipment/update/{id}
     * Body (JSON): { "name": "...", "date": "...", "status": "...",
     *               "source": "...", "destination": "...", "weight": 7.0 }
     */
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateShipment(@PathVariable int id, @RequestBody Shipment s)
    {
        try 
        {
            String result = service.updateShipment(id, s);
            return ResponseEntity.status(HttpStatus.OK).body(result);
        } 
        catch (IllegalArgumentException e) 
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating shipment: " + e.getMessage());
        }
    }
}
