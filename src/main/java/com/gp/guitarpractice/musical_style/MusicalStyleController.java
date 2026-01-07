package com.gp.guitarpractice.musical_style;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/musical-styles")
@Tag(name = "Musical Style", description = "Musical style management APIs")
public class MusicalStyleController {

    private final MusicalStyleService musicalStyleService;

    public MusicalStyleController(MusicalStyleService musicalStyleService) {
        this.musicalStyleService = musicalStyleService;
    }

    @PostMapping
    @Operation(summary = "Create a new musical style", description = "Creates a new musical style with the provided details")
    public ResponseEntity<MusicalStyleResponse> createMusicalStyle(@Valid @RequestBody MusicalStyleRequest request) {
        MusicalStyleResponse response = musicalStyleService.createMusicalStyle(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get musical style by ID", description = "Retrieves a musical style by its ID")
    public ResponseEntity<MusicalStyleResponse> getMusicalStyleById(@PathVariable Long id) {
        MusicalStyleResponse response = musicalStyleService.getMusicalStyleById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Get all musical styles", description = "Retrieves all musical styles")
    public ResponseEntity<List<MusicalStyleResponse>> getAllMusicalStyles() {
        List<MusicalStyleResponse> response = musicalStyleService.getAllMusicalStyles();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update musical style", description = "Updates an existing musical style")
    public ResponseEntity<MusicalStyleResponse> updateMusicalStyle(@PathVariable Long id, @Valid @RequestBody MusicalStyleRequest request) {
        MusicalStyleResponse response = musicalStyleService.updateMusicalStyle(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete musical style", description = "Deletes a musical style by its ID")
    public ResponseEntity<Void> deleteMusicalStyle(@PathVariable Long id) {
        musicalStyleService.deleteMusicalStyle(id);
        return ResponseEntity.noContent().build();
    }
}

