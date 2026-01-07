package com.gp.guitarpractice.musical_style;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MusicalStyleServiceTest {

    @Mock
    private MusicalStyleRepository musicalStyleRepository;

    @InjectMocks
    private MusicalStyleService musicalStyleService;

    private MusicalStyle testStyle;
    private MusicalStyleRequest testRequest;

    @BeforeEach
    void setUp() {
        testStyle = MusicalStyle.builder()
                .id(1L)
                .styleName("Blues")
                .description("Traditional blues music")
                .build();

        testRequest = MusicalStyleRequest.builder()
                .styleName("Blues")
                .description("Traditional blues music")
                .build();
    }

    @Test
    void createMusicalStyle_Success() {
        when(musicalStyleRepository.existsByStyleName(anyString())).thenReturn(false);
        when(musicalStyleRepository.save(any(MusicalStyle.class))).thenReturn(testStyle);

        MusicalStyleResponse response = musicalStyleService.createMusicalStyle(testRequest);

        assertNotNull(response);
        assertEquals("Blues", response.getStyleName());
        assertEquals("Traditional blues music", response.getDescription());
        verify(musicalStyleRepository).save(any(MusicalStyle.class));
    }

    @Test
    void createMusicalStyle_ThrowsException_WhenStyleExists() {
        when(musicalStyleRepository.existsByStyleName(anyString())).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            musicalStyleService.createMusicalStyle(testRequest);
        });

        assertTrue(exception.getMessage().contains("Musical style already exists"));
        verify(musicalStyleRepository, never()).save(any(MusicalStyle.class));
    }

    @Test
    void getMusicalStyleById_Success() {
        when(musicalStyleRepository.findById(1L)).thenReturn(Optional.of(testStyle));

        MusicalStyleResponse response = musicalStyleService.getMusicalStyleById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Blues", response.getStyleName());
    }

    @Test
    void getMusicalStyleById_ThrowsException_WhenNotFound() {
        when(musicalStyleRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            musicalStyleService.getMusicalStyleById(1L);
        });

        assertTrue(exception.getMessage().contains("Musical style not found"));
    }

    @Test
    void getAllMusicalStyles_Success() {
        MusicalStyle style2 = MusicalStyle.builder()
                .id(2L)
                .styleName("Rock")
                .description("Rock music")
                .build();

        when(musicalStyleRepository.findAll()).thenReturn(Arrays.asList(testStyle, style2));

        List<MusicalStyleResponse> responses = musicalStyleService.getAllMusicalStyles();

        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals("Blues", responses.get(0).getStyleName());
        assertEquals("Rock", responses.get(1).getStyleName());
    }

    @Test
    void updateMusicalStyle_Success() {
        MusicalStyleRequest updateRequest = MusicalStyleRequest.builder()
                .styleName("Blues Updated")
                .description("Updated description")
                .build();

        MusicalStyle updatedStyle = MusicalStyle.builder()
                .id(1L)
                .styleName("Blues Updated")
                .description("Updated description")
                .build();

        when(musicalStyleRepository.findById(1L)).thenReturn(Optional.of(testStyle));
        when(musicalStyleRepository.existsByStyleName("Blues Updated")).thenReturn(false);
        when(musicalStyleRepository.save(any(MusicalStyle.class))).thenReturn(updatedStyle);

        MusicalStyleResponse response = musicalStyleService.updateMusicalStyle(1L, updateRequest);

        assertNotNull(response);
        assertEquals("Blues Updated", response.getStyleName());
        assertEquals("Updated description", response.getDescription());
    }

    @Test
    void updateMusicalStyle_ThrowsException_WhenNameAlreadyExists() {
        MusicalStyleRequest updateRequest = MusicalStyleRequest.builder()
                .styleName("Rock")
                .description("Updated description")
                .build();

        when(musicalStyleRepository.findById(1L)).thenReturn(Optional.of(testStyle));
        when(musicalStyleRepository.existsByStyleName("Rock")).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            musicalStyleService.updateMusicalStyle(1L, updateRequest);
        });

        assertTrue(exception.getMessage().contains("Musical style already exists"));
    }

    @Test
    void deleteMusicalStyle_Success() {
        when(musicalStyleRepository.existsById(1L)).thenReturn(true);
        doNothing().when(musicalStyleRepository).deleteById(1L);

        assertDoesNotThrow(() -> musicalStyleService.deleteMusicalStyle(1L));

        verify(musicalStyleRepository).deleteById(1L);
    }

    @Test
    void deleteMusicalStyle_ThrowsException_WhenNotFound() {
        when(musicalStyleRepository.existsById(1L)).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            musicalStyleService.deleteMusicalStyle(1L);
        });

        assertTrue(exception.getMessage().contains("Musical style not found"));
        verify(musicalStyleRepository, never()).deleteById(1L);
    }
}

