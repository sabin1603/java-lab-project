package com.gp.guitarpractice.setup;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/setups")
@Tag(name = "Setup", description = "Setup management APIs")
public class SetupController {

    private final SetupService setupService;

    public SetupController(SetupService setupService) {
        this.setupService = setupService;
    }

    @PostMapping
    @Operation(summary = "Create a new setup", description = "Creates a new gear setup with associated gear items and musical styles")
    public ResponseEntity<SetupResponse> createSetup(@Valid @RequestBody SetupRequest request) {
        SetupResponse response = setupService.createSetup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get setup by ID", description = "Retrieves a setup by its ID with all associated gear and styles")
    public ResponseEntity<SetupResponse> getSetupById(@PathVariable Long id) {
        SetupResponse response = setupService.getSetupById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Get all setups", description = "Retrieves all setups")
    public ResponseEntity<List<SetupResponse>> getAllSetups() {
        List<SetupResponse> response = setupService.getAllSetups();
        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}")
    @Operation(summary = "Update setup", description = "Updates an existing setup")
    public ResponseEntity<SetupResponse> updateSetup(@PathVariable Long id, @Valid @RequestBody SetupRequest request) {
        SetupResponse response = setupService.updateSetup(id, request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/toggle-favorite")
    @Operation(summary = "Toggle setup favorite status", description = "Toggles the favorite status of a setup")
    public ResponseEntity<SetupResponse> toggleFavorite(@PathVariable Long id) {
        SetupResponse response = setupService.toggleFavorite(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete setup", description = "Deletes a setup by its ID")
    public ResponseEntity<Void> deleteSetup(@PathVariable Long id) {
        setupService.deleteSetup(id);
        return ResponseEntity.noContent().build();
    }
}

