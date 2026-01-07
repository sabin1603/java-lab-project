package com.gp.guitarpractice.gear;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gear")
@Tag(name = "Gear", description = "Gear management APIs")
public class GearController {

    private final GearService gearService;

    public GearController(GearService gearService) {
        this.gearService = gearService;
    }

    @PostMapping
    @Operation(summary = "Create new gear", description = "Creates a new gear item with the provided details")
    public ResponseEntity<GearResponse> createGear(@Valid @RequestBody GearRequest request) {
        GearResponse response = gearService.createGear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get gear by ID", description = "Retrieves a gear item by its ID")
    public ResponseEntity<GearResponse> getGearById(@PathVariable Long id) {
        GearResponse response = gearService.getGearById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Get all gear", description = "Retrieves all gear items")
    public ResponseEntity<List<GearResponse>> getAllGear() {
        List<GearResponse> response = gearService.getAllGear();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get gear by user ID", description = "Retrieves all gear items belonging to a specific user")
    public ResponseEntity<List<GearResponse>> getGearByUserId(@PathVariable Long userId) {
        List<GearResponse> response = gearService.getGearByUserId(userId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update gear", description = "Updates an existing gear item")
    public ResponseEntity<GearResponse> updateGear(@PathVariable Long id, @Valid @RequestBody GearRequest request) {
        GearResponse response = gearService.updateGear(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete gear", description = "Deletes a gear item by its ID")
    public ResponseEntity<Void> deleteGear(@PathVariable Long id) {
        gearService.deleteGear(id);
        return ResponseEntity.noContent().build();
    }
}

