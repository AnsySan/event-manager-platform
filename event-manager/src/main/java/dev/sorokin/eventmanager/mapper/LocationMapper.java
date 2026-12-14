package dev.sorokin.eventmanager.mapper;

import dev.sorokin.eventmanager.domain.LocationDomain;
import dev.sorokin.eventmanager.dto.LocationRequest;
import dev.sorokin.eventmanager.entity.Location;
import org.springframework.stereotype.Component;

@Component
public class LocationMapper {

    public LocationDomain toDomain(LocationRequest locationRequest) {
        return new LocationDomain(
                null,
                locationRequest.name(),
                locationRequest.address(),
                locationRequest.capacity(),
                locationRequest.description()
        );
    }

    public LocationRequest toDto(LocationDomain locationDomain) {
        return new LocationRequest(
                locationDomain.name(),
                locationDomain.address(),
                locationDomain.capacity(),
                locationDomain.description()
        );
    }

    public Location toEntity(LocationDomain locationDomain) {
        return new Location(
                locationDomain.id(),
                locationDomain.name(),
                locationDomain.address(),
                locationDomain.capacity(),
                locationDomain.description()
        );
    }

    public LocationDomain toDomain(Location location) {
        return new LocationDomain(
                location.getId(),
                location.getName(),
                location.getAddress(),
                location.getCapacity(),
                location.getDescription()
        );
    }
}
