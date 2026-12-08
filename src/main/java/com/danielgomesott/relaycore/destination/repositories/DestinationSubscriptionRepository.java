package com.danielgomesott.relaycore.destination.repositories;

import com.danielgomesott.relaycore.destination.entities.DestinationSubscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DestinationSubscriptionRepository extends JpaRepository<DestinationSubscription, UUID> {
}
