package com.danielgomesott.relaycore.destination.repositories;

import com.danielgomesott.relaycore.destination.entities.Destination;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DestinationRepository extends JpaRepository<Destination, UUID> {
    boolean existsByNameIgnoreCase(@NotBlank(message = "O nome do destino é obrigatório") String name);
}
