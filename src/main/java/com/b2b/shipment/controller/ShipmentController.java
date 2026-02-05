package com.b2b.shipment.controller;

import com.b2b.shipment.dto.ShipmentRequest;
import com.b2b.shipment.model.shipment;
import com.b2b.shipment.repository.ShipmentRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/ship")
public class ShipmentController {

    private final ShipmentRepository repo;

    public ShipmentController(ShipmentRepository repo) {
        this.repo = repo;
    }


    @PostMapping
    public shipment createShipment(@RequestBody ShipmentRequest req)
    {
        shipment s=new shipment();
        s.setOrderId(req.getOrderId());
        s.setCarrier((req.getCarrier()));
        s.setTrackingNumber("FEDEX-"+ UUID.randomUUID().toString().substring(0,8));
        s.setStatus("SHIPPED");

        return repo.save(s);


    }
}
