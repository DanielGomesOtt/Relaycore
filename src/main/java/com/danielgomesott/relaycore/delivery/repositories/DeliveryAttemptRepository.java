package com.danielgomesott.relaycore.delivery.repositories;

import com.danielgomesott.relaycore.delivery.entities.DeliveryAttempts;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DeliveryAttemptRepository extends JpaRepository<DeliveryAttempts, UUID> {
}
