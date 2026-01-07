package com.gp.guitarpractice.gear;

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
class GearServiceTest {

    @Mock
    private GearRepository gearRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private BrandRepository brandRepository;

    @InjectMocks
    private GearService gearService;

    private User testUser;
    private Brand testBrand;
    private Gear testGear;
    private GearRequest testRequest;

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

        testGear = Gear.builder()
                .id(1L)
                .user(testUser)
                .brand(testBrand)
                .name("Blues Junior")
                .type("Amplifier")
                .model("Blues Junior IV")
                .build();

        testRequest = GearRequest.builder()
                .userId(1L)
                .brandId(1L)
                .name("Blues Junior")
                .type("Amplifier")
                .model("Blues Junior IV")
                .build();
    }

    @Test
    void createGear_Success() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(brandRepository.findById(1L)).thenReturn(Optional.of(testBrand));
        when(gearRepository.save(any(Gear.class))).thenReturn(testGear);

        GearResponse response = gearService.createGear(testRequest);

        assertNotNull(response);
        assertEquals("Blues Junior", response.getName());
        assertEquals("Amplifier", response.getType());
        assertEquals(1L, response.getUserId());
        assertEquals(1L, response.getBrandId());
        verify(gearRepository).save(any(Gear.class));
    }

    @Test
    void createGear_ThrowsException_WhenUserNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            gearService.createGear(testRequest);
        });

        assertTrue(exception.getMessage().contains("User not found"));
        verify(gearRepository, never()).save(any(Gear.class));
    }

    @Test
    void createGear_ThrowsException_WhenBrandNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(brandRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            gearService.createGear(testRequest);
        });

        assertTrue(exception.getMessage().contains("Brand not found"));
        verify(gearRepository, never()).save(any(Gear.class));
    }

    @Test
    void getGearById_Success() {
        when(gearRepository.findById(1L)).thenReturn(Optional.of(testGear));

        GearResponse response = gearService.getGearById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Blues Junior", response.getName());
    }

    @Test
    void getGearById_ThrowsException_WhenNotFound() {
        when(gearRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            gearService.getGearById(1L);
        });

        assertTrue(exception.getMessage().contains("Gear not found"));
    }

    @Test
    void getAllGear_Success() {
        Gear gear2 = Gear.builder()
                .id(2L)
                .user(testUser)
                .brand(testBrand)
                .name("Tubescreamer")
                .type("Pedal")
                .model("TS9")
                .build();

        when(gearRepository.findAll()).thenReturn(Arrays.asList(testGear, gear2));

        List<GearResponse> responses = gearService.getAllGear();

        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals("Blues Junior", responses.get(0).getName());
        assertEquals("Tubescreamer", responses.get(1).getName());
    }

    @Test
    void getGearByUserId_Success() {
        when(gearRepository.findByUserId(1L)).thenReturn(Arrays.asList(testGear));

        List<GearResponse> responses = gearService.getGearByUserId(1L);

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals("Blues Junior", responses.get(0).getName());
    }

    @Test
    void updateGear_Success() {
        GearRequest updateRequest = GearRequest.builder()
                .userId(1L)
                .brandId(1L)
                .name("Blues Junior Updated")
                .type("Amplifier")
                .model("Blues Junior IV")
                .build();

        Gear updatedGear = Gear.builder()
                .id(1L)
                .user(testUser)
                .brand(testBrand)
                .name("Blues Junior Updated")
                .type("Amplifier")
                .model("Blues Junior IV")
                .build();

        when(gearRepository.findById(1L)).thenReturn(Optional.of(testGear));
        when(brandRepository.findById(1L)).thenReturn(Optional.of(testBrand));
        when(gearRepository.save(any(Gear.class))).thenReturn(updatedGear);

        GearResponse response = gearService.updateGear(1L, updateRequest);

        assertNotNull(response);
        assertEquals("Blues Junior Updated", response.getName());
    }

    @Test
    void deleteGear_Success() {
        when(gearRepository.existsById(1L)).thenReturn(true);
        doNothing().when(gearRepository).deleteById(1L);

        assertDoesNotThrow(() -> gearService.deleteGear(1L));

        verify(gearRepository).deleteById(1L);
    }

    @Test
    void deleteGear_ThrowsException_WhenNotFound() {
        when(gearRepository.existsById(1L)).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            gearService.deleteGear(1L);
        });

        assertTrue(exception.getMessage().contains("Gear not found"));
        verify(gearRepository, never()).deleteById(1L);
    }
}

