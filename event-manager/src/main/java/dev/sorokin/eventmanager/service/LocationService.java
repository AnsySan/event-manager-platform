package dev.sorokin.eventmanager.service;

import dev.sorokin.eventmanager.domain.LocationDomain;
import dev.sorokin.eventmanager.dto.LocationRequest;
import dev.sorokin.eventmanager.entity.Location;
import dev.sorokin.eventmanager.exception.ResourceNotFoundException;
import dev.sorokin.eventmanager.mapper.LocationMapper;
import dev.sorokin.eventmanager.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final LocationMapper locationMapper;

    private final LocationRepository locationRepository;

    public List<LocationRequest> getAllLocations(){
        return locationRepository.findAll().stream().map(locationMapper::toDomain).map(locationMapper::toDto).toList();
    }

    @Transactional
    public LocationDomain createLocation(LocationDomain locationDomain){
        Location location = locationMapper.toEntity(locationDomain);
        location.setId(null);
        Location savedEntity = locationRepository.save(location);
        return locationMapper.toDomain(savedEntity);
    }

    public LocationDomain getLocationById(Long locationId) {
        Location location = locationRepository.findById(locationId).orElseThrow(() -> new ResourceNotFoundException("Локация с ID " + locationId + " не найдена"));
        return locationMapper.toDomain(location);
    }

    @Transactional
    public void deleteLocation(Long locationId) {
        Location existingEntity = locationRepository.findById(locationId).orElseThrow(() -> new ResourceNotFoundException("Локация с ID " + locationId + " не найдена"));
        locationRepository.delete(existingEntity);
    }

    @Transactional
    public LocationDomain updateLocation(Long locationId, LocationDomain locationDomain) {
        Location existingEntity = locationRepository.findById(locationId).orElseThrow(() -> new ResourceNotFoundException("Локация с ID " + locationId + " не найдена"));

        Location location = locationMapper.toEntity(
                new LocationDomain(
                        existingEntity.getId(),
                        locationDomain.name(),
                        locationDomain.address(),
                        locationDomain.capacity(),
                        locationDomain.description()
                )
        );

        Location savedLocation = locationRepository.save(location);
        return locationMapper.toDomain(savedLocation);
    }
}
