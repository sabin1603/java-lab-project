package com.gp.guitarpractice.musical_style;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MusicalStyleService {

    private final MusicalStyleRepository musicalStyleRepository;

    public MusicalStyleService(MusicalStyleRepository musicalStyleRepository) {
        this.musicalStyleRepository = musicalStyleRepository;
    }

    @Transactional
    public MusicalStyleResponse createMusicalStyle(MusicalStyleRequest request) {
        if (musicalStyleRepository.existsByStyleName(request.getStyleName())) {
            throw new RuntimeException("Musical style already exists with name: " + request.getStyleName());
        }

        MusicalStyle style = MusicalStyle.builder()
                .styleName(request.getStyleName())
                .description(request.getDescription())
                .build();

        MusicalStyle savedStyle = musicalStyleRepository.save(style);
        return mapToResponse(savedStyle);
    }

    @Transactional(readOnly = true)
    public MusicalStyleResponse getMusicalStyleById(Long id) {
        MusicalStyle style = musicalStyleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Musical style not found with id: " + id));
        return mapToResponse(style);
    }

    @Transactional(readOnly = true)
    public List<MusicalStyleResponse> getAllMusicalStyles() {
        return musicalStyleRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public MusicalStyleResponse updateMusicalStyle(Long id, MusicalStyleRequest request) {
        MusicalStyle style = musicalStyleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Musical style not found with id: " + id));

        if (!style.getStyleName().equals(request.getStyleName()) &&
            musicalStyleRepository.existsByStyleName(request.getStyleName())) {
            throw new RuntimeException("Musical style already exists with name: " + request.getStyleName());
        }

        style.setStyleName(request.getStyleName());
        style.setDescription(request.getDescription());

        MusicalStyle updatedStyle = musicalStyleRepository.save(style);
        return mapToResponse(updatedStyle);
    }

    @Transactional
    public void deleteMusicalStyle(Long id) {
        if (!musicalStyleRepository.existsById(id)) {
            throw new RuntimeException("Musical style not found with id: " + id);
        }
        musicalStyleRepository.deleteById(id);
    }

    private MusicalStyleResponse mapToResponse(MusicalStyle style) {
        return MusicalStyleResponse.builder()
                .id(style.getId())
                .styleName(style.getStyleName())
                .description(style.getDescription())
                .build();
    }
}

