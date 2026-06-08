package com.pxc.restaurant_api.locations;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class LocationService {
    private final LocationRepository locationRepository;

    public List<LocationDto> getAllLocations() {
        return locationRepository
                .findAll()
                .stream()
                .map(l -> new LocationDto(l.getId(), l.getName()))
                .toList();
    }

    public LocationDto addLocation(LocationAddRequest request) {
        var location = new Location();
        location.setName(request.getName());
        locationRepository.save(location);

        return new LocationDto(location.getId(), location.getName());
    }

    public void updateLocation(Integer id, LocationUpdateRequest request) {
        var location = locationRepository
                .findById(id)
                .orElseThrow(LocationNotFoundException::new);
        location.setName(request.getName());
        locationRepository.save(location);
    }

    public void deleteLocation(Integer id) {
        var location = locationRepository
                .findById(id)
                .orElseThrow(LocationNotFoundException::new);
        locationRepository.delete(location);
    }
}
