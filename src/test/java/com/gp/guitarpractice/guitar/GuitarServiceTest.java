package com.gp.guitarpractice.guitar;

import com.gp.guitarpractice.brand.Brand;
import com.gp.guitarpractice.brand.BrandRepository;
import com.gp.guitarpractice.user.User;
import com.gp.guitarpractice.user.UserRepository;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GuitarServiceTest {

    @Mock
    private GuitarRepository guitarRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private BrandRepository brandRepository;

    @InjectMocks
    private GuitarService guitarService;

    private User testUser;
    private Brand testBrand;
    private Guitar testGuitar;
    private GuitarRequest testRequest;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .password("password123")
                .build();

        testBrand = Brand.builder()
                .id(1L)
                .name("Fender")
                .website("https://www.fender.com")
                .country("USA")
                .build();

        testGuitar = Guitar.builder()
                .id(1L)
                .user(testUser)
                .brand(testBrand)
                .name("My Strat")
                .model("Stratocaster")
                .type("Electric")
                .pickups("SSS")
                .tuning("Standard E")
                .build();

        testRequest = GuitarRequest.builder()
                .userId(1L)
                .brandId(1L)
                .name("My Strat")
                .model("Stratocaster")
                .type("Electric")
                .pickups("SSS")
                .tuning("Standard E")
                .build();
    }

    @Test
    void createGuitar_Success() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(brandRepository.findById(1L)).thenReturn(Optional.of(testBrand));
        when(guitarRepository.save(any(Guitar.class))).thenReturn(testGuitar);

        GuitarResponse response = guitarService.createGuitar(testRequest);

        assertNotNull(response);
        assertEquals("My Strat", response.getName());
        assertEquals("Stratocaster", response.getModel());
        assertEquals("Electric", response.getType());
        assertEquals("SSS", response.getPickups());
        assertEquals("Standard E", response.getTuning());
        verify(guitarRepository).save(any(Guitar.class));
    }

    @Test
    void createGuitar_ThrowsException_WhenUserNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            guitarService.createGuitar(testRequest);
        });

        assertTrue(exception.getMessage().contains("User not found"));
        verify(guitarRepository, never()).save(any(Guitar.class));
    }

    @Test
    void createGuitar_ThrowsException_WhenBrandNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(brandRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            guitarService.createGuitar(testRequest);
        });

        assertTrue(exception.getMessage().contains("Brand not found"));
        verify(guitarRepository, never()).save(any(Guitar.class));
    }

    @Test
    void getGuitarById_Success() {
        when(guitarRepository.findById(1L)).thenReturn(Optional.of(testGuitar));

        GuitarResponse response = guitarService.getGuitarById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("My Strat", response.getName());
        assertEquals("Stratocaster", response.getModel());
    }

    @Test
    void getGuitarById_ThrowsException_WhenNotFound() {
        when(guitarRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            guitarService.getGuitarById(1L);
        });

        assertTrue(exception.getMessage().contains("Guitar not found"));
    }

    @Test
    void getAllGuitars_Success() {
        Guitar guitar2 = Guitar.builder()
                .id(2L)
                .user(testUser)
                .brand(testBrand)
                .name("My Les Paul")
                .model("Les Paul Standard")
                .type("Electric")
                .pickups("HH")
                .tuning("Standard E")
                .build();

        when(guitarRepository.findAll()).thenReturn(Arrays.asList(testGuitar, guitar2));

        List<GuitarResponse> responses = guitarService.getAllGuitars();

        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals("My Strat", responses.get(0).getName());
        assertEquals("My Les Paul", responses.get(1).getName());
    }

    @Test
    void getGuitarsByUserId_Success() {
        when(guitarRepository.findByUserId(1L)).thenReturn(Arrays.asList(testGuitar));

        List<GuitarResponse> responses = guitarService.getGuitarsByUserId(1L);

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals("My Strat", responses.get(0).getName());
    }

    @Test
    void updateGuitar_Success() {
        GuitarRequest updateRequest = GuitarRequest.builder()
                .userId(1L)
                .brandId(1L)
                .name("My Updated Strat")
                .model("Stratocaster")
                .type("Electric")
                .pickups("HSS")
                .tuning("Drop D")
                .build();

        Guitar updatedGuitar = Guitar.builder()
                .id(1L)
                .user(testUser)
                .brand(testBrand)
                .name("My Updated Strat")
                .model("Stratocaster")
                .type("Electric")
                .pickups("HSS")
                .tuning("Drop D")
                .build();

        when(guitarRepository.findById(1L)).thenReturn(Optional.of(testGuitar));
        when(brandRepository.findById(1L)).thenReturn(Optional.of(testBrand));
        when(guitarRepository.save(any(Guitar.class))).thenReturn(updatedGuitar);

        GuitarResponse response = guitarService.updateGuitar(1L, updateRequest);

        assertNotNull(response);
        assertEquals("My Updated Strat", response.getName());
        assertEquals("HSS", response.getPickups());
        assertEquals("Drop D", response.getTuning());
    }

    @Test
    void deleteGuitar_Success() {
        when(guitarRepository.existsById(1L)).thenReturn(true);
        doNothing().when(guitarRepository).deleteById(1L);

        assertDoesNotThrow(() -> guitarService.deleteGuitar(1L));

        verify(guitarRepository).deleteById(1L);
    }

    @Test
    void deleteGuitar_ThrowsException_WhenNotFound() {
        when(guitarRepository.existsById(1L)).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            guitarService.deleteGuitar(1L);
        });

        assertTrue(exception.getMessage().contains("Guitar not found"));
        verify(guitarRepository, never()).deleteById(1L);
    }
}

