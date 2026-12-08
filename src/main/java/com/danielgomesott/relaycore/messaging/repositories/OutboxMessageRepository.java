package com.danielgomesott.relaycore.messaging.repositories;

import com.danielgomesott.relaycore.messaging.entities.OutboxMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OutboxMessageRepository extends JpaRepository<OutboxMessage, UUID> {
}
