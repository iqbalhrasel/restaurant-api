package com.pxc.restaurant_api.locations;

import com.pxc.restaurant_api.commons.ErrorDto;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("locations")
public class LocationController {
    private final LocationService locationService;

    @GetMapping
    public ResponseEntity<List<LocationDto>> getAllLocations(){
        return ResponseEntity.ok(locationService.getAllLocations());
    }

    @PostMapping("/admin")
    public ResponseEntity<LocationDto> addLocation(@Valid @RequestBody LocationAddRequest request){
        return ResponseEntity.ok(locationService.addLocation(request));
    }

    @PutMapping("/admin/{id}")
    public ResponseEntity<Void> updateLocation(@PathVariable(name = "id") Integer id,
                                                      @Valid @RequestBody LocationUpdateRequest request){
        locationService.updateLocation(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/admin/{id}")
    public ResponseEntity<Void> deleteLocation(@PathVariable(name = "id") Integer id){
        locationService.deleteLocation(id);
        return ResponseEntity.ok().build();
    }

    @ExceptionHandler(LocationNotFoundException.class)
    public ResponseEntity<ErrorDto> handleLocationNotFound(){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorDto("Location not found"));
    }
}
