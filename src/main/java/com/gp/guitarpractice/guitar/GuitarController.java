package com.gp.guitarpractice.guitar;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guitars")
@Tag(name = "Guitar", description = "Guitar management APIs")
public class GuitarController {

    private final GuitarService guitarService;

    public GuitarController(GuitarService guitarService) {
        this.guitarService = guitarService;
    }

    @PostMapping
    @Operation(summary = "Create a new guitar", description = "Creates a new guitar with the provided details")
    public ResponseEntity<GuitarResponse> createGuitar(@Valid @RequestBody GuitarRequest request) {
        GuitarResponse response = guitarService.createGuitar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get guitar by ID", description = "Retrieves a guitar by its ID")
    public ResponseEntity<GuitarResponse> getGuitarById(@PathVariable Long id) {
        GuitarResponse response = guitarService.getGuitarById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Get all guitars", description = "Retrieves all guitars")
    public ResponseEntity<List<GuitarResponse>> getAllGuitars() {
        List<GuitarResponse> response = guitarService.getAllGuitars();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get guitars by user ID", description = "Retrieves all guitars belonging to a specific user")
    public ResponseEntity<List<GuitarResponse>> getGuitarsByUserId(@PathVariable Long userId) {
        List<GuitarResponse> response = guitarService.getGuitarsByUserId(userId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update guitar", description = "Updates an existing guitar")
    public ResponseEntity<GuitarResponse> updateGuitar(@PathVariable Long id, @Valid @RequestBody GuitarRequest request) {
        GuitarResponse response = guitarService.updateGuitar(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete guitar", description = "Deletes a guitar by its ID")
    public ResponseEntity<Void> deleteGuitar(@PathVariable Long id) {
        guitarService.deleteGuitar(id);
        return ResponseEntity.noContent().build();
    }
}

