package com.danielgomesott.relaycore.destination.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record FindAllDestinationsResponse(
    UUID id,
    String name,
    String url,
    boolean enabled,
    Integer timeoutMs,
    Integer maxAttempts,
    List<String> subscribedEvents,
    Instant createdAt 
) {

}
