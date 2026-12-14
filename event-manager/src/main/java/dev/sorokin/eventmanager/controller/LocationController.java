package dev.sorokin.eventmanager.controller;

import dev.sorokin.eventmanager.domain.LocationDomain;
import dev.sorokin.eventmanager.dto.LocationRequest;
import dev.sorokin.eventmanager.entity.Location;
import dev.sorokin.eventmanager.mapper.LocationMapper;
import dev.sorokin.eventmanager.service.LocationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locations")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;
    private final LocationMapper locationMapper;

    @GetMapping
    public ResponseEntity<List<LocationRequest>> getAllLocations() {
        List<LocationRequest> locations = locationService.getAllLocation()
                .stream()
                .map(locationMapper::toDto)
                .toList();;

        return ResponseEntity.ok(locations);
    }

    @PostMapping
    public ResponseEntity<LocationRequest> createLocation(@Valid @RequestBody LocationRequest locationRequest) {

        LocationDomain locationDomain = locationMapper.toDomain(locationRequest);
        LocationDomain createdLocation = locationService.createLocation(locationDomain);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(locationMapper.toDto(createdLocation));
    }

    @GetMapping("/{locationId}")
    public ResponseEntity<LocationRequest> getLocationById(@PathVariable Long locationId) {
        LocationDomain location = locationService.getLocationById(locationId);

        return ResponseEntity.ok(locationMapper.toDto(location));
    }

    @PutMapping("/{locationId}")
    public ResponseEntity<LocationRequest> updateLocation(@PathVariable Long locationId, @Valid @RequestBody LocationRequest request) {

        LocationDomain location = locationMapper.toDomain(request);
        LocationDomain updateLocation = locationService.updateLocation(locationId, location);

        return ResponseEntity.ok(locationMapper.toDto(updateLocation));
    }

    @DeleteMapping("/{locationId}")
    public ResponseEntity<Void> deleteLocation(@PathVariable Long locationId) {
        locationService.deleteLocation(locationId);
        return ResponseEntity.noContent().build();
    }
}
