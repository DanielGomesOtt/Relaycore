package com.danielgomesott.relaycore.delivery.repositories;

import com.danielgomesott.relaycore.delivery.entities.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DeliveryRepository extends JpaRepository<Delivery, UUID> {
}
