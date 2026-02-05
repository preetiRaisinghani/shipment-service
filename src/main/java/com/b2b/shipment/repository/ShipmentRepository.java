package com.b2b.shipment.repository;

import com.b2b.shipment.model.shipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipmentRepository extends JpaRepository<shipment,Long> {

}
