package com.danielgomesott.relaycore.events.repositories;

import com.danielgomesott.relaycore.events.entities.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {
}
