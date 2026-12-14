package dev.sorokin.eventmanager.domain;

public record LocationDomain(
        Long id,
        String name,
        String address,
        int capacity,
        String description
) {
}
