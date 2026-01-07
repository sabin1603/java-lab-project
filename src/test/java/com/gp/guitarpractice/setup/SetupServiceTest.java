package com.gp.guitarpractice.setup;

import com.gp.guitarpractice.brand.Brand;
import com.gp.guitarpractice.gear.Gear;
import com.gp.guitarpractice.gear.GearRepository;
import com.gp.guitarpractice.musical_style.MusicalStyle;
import com.gp.guitarpractice.musical_style.MusicalStyleRepository;
import com.gp.guitarpractice.setup_gear.SetupGear;
import com.gp.guitarpractice.setup_gear.SetupGearRepository;
import com.gp.guitarpractice.setup_style.SetupStyle;
import com.gp.guitarpractice.setup_style.SetupStyleRepository;
import com.gp.guitarpractice.user.User;
import com.gp.guitarpractice.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SetupServiceTest {

    @Mock
    private SetupRepository setupRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private GearRepository gearRepository;

    @Mock
    private MusicalStyleRepository musicalStyleRepository;

    @Mock
    private SetupGearRepository setupGearRepository;

    @Mock
    private SetupStyleRepository setupStyleRepository;

    @InjectMocks
    private SetupService setupService;

    private User testUser;
    private Brand testBrand;
    private Gear testGear;
    private MusicalStyle testStyle;
    private Setup testSetup;
    private SetupRequest testRequest;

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

        testStyle = MusicalStyle.builder()
                .id(1L)
                .styleName("Blues")
                .description("Traditional blues music")
                .build();

        testSetup = Setup.builder()
                .id(1L)
                .user(testUser)
                .name("My Blues Setup")
                .description("Setup for playing blues")
                .createdAt(LocalDateTime.now())
                .isFavourite(false)
                .build();

        SetupRequest.SetupGearItem gearItem = SetupRequest.SetupGearItem.builder()
                .gearId(1L)
                .positionOrder(1)
                .settingsNotes("Volume at 5")
                .build();

        testRequest = SetupRequest.builder()
                .userId(1L)
                .name("My Blues Setup")
                .description("Setup for playing blues")
                .isFavourite(false)
                .gearItems(Arrays.asList(gearItem))
                .styleIds(Arrays.asList(1L))
                .build();
    }

    @Test
    void createSetup_Success() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(setupRepository.save(any(Setup.class))).thenReturn(testSetup);
        when(gearRepository.findById(1L)).thenReturn(Optional.of(testGear));
        when(musicalStyleRepository.findById(1L)).thenReturn(Optional.of(testStyle));
        when(setupGearRepository.save(any(SetupGear.class))).thenReturn(new SetupGear());
        when(setupStyleRepository.save(any(SetupStyle.class))).thenReturn(new SetupStyle());

        // Mock for getSetupById call
        when(setupRepository.findById(1L)).thenReturn(Optional.of(testSetup));
        when(setupGearRepository.findBySetupIdOrderByPositionOrderAsc(1L)).thenReturn(Collections.emptyList());
        when(setupStyleRepository.findBySetupId(1L)).thenReturn(Collections.emptyList());

        SetupResponse response = setupService.createSetup(testRequest);

        assertNotNull(response);
        assertEquals("My Blues Setup", response.getName());
        verify(setupRepository, atLeastOnce()).save(any(Setup.class));
        verify(setupGearRepository).save(any(SetupGear.class));
        verify(setupStyleRepository).save(any(SetupStyle.class));
    }

    @Test
    void createSetup_ThrowsException_WhenUserNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            setupService.createSetup(testRequest);
        });

        assertTrue(exception.getMessage().contains("User not found"));
        verify(setupRepository, never()).save(any(Setup.class));
    }

    @Test
    void createSetup_ThrowsException_WhenGearNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(setupRepository.save(any(Setup.class))).thenReturn(testSetup);
        when(gearRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            setupService.createSetup(testRequest);
        });

        assertTrue(exception.getMessage().contains("Gear not found"));
    }

    @Test
    void getSetupById_Success() {
        when(setupRepository.findById(1L)).thenReturn(Optional.of(testSetup));
        when(setupGearRepository.findBySetupIdOrderByPositionOrderAsc(1L)).thenReturn(Collections.emptyList());
        when(setupStyleRepository.findBySetupId(1L)).thenReturn(Collections.emptyList());

        SetupResponse response = setupService.getSetupById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("My Blues Setup", response.getName());
    }

    @Test
    void getSetupById_ThrowsException_WhenNotFound() {
        when(setupRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            setupService.getSetupById(1L);
        });

        assertTrue(exception.getMessage().contains("Setup not found"));
    }

    @Test
    void getAllSetups_Success() {
        Setup setup2 = Setup.builder()
                .id(2L)
                .user(testUser)
                .name("Rock Setup")
                .description("Setup for rock")
                .createdAt(LocalDateTime.now())
                .isFavourite(true)
                .build();

        when(setupRepository.findAll()).thenReturn(Arrays.asList(testSetup, setup2));
        when(setupGearRepository.findBySetupIdOrderByPositionOrderAsc(anyLong())).thenReturn(Collections.emptyList());
        when(setupStyleRepository.findBySetupId(anyLong())).thenReturn(Collections.emptyList());

        List<SetupResponse> responses = setupService.getAllSetups();

        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals("My Blues Setup", responses.get(0).getName());
        assertEquals("Rock Setup", responses.get(1).getName());
    }

    @Test
    void updateSetup_Success() {
        SetupRequest updateRequest = SetupRequest.builder()
                .userId(1L)
                .name("Updated Blues Setup")
                .description("Updated description")
                .isFavourite(true)
                .gearItems(Collections.emptyList())
                .styleIds(Collections.emptyList())
                .build();

        Setup updatedSetup = Setup.builder()
                .id(1L)
                .user(testUser)
                .name("Updated Blues Setup")
                .description("Updated description")
                .createdAt(LocalDateTime.now())
                .isFavourite(true)
                .build();

        when(setupRepository.findById(1L)).thenReturn(Optional.of(testSetup));
        when(setupRepository.save(any(Setup.class))).thenReturn(updatedSetup);
        doNothing().when(setupGearRepository).deleteBySetupId(1L);
        doNothing().when(setupStyleRepository).deleteBySetupId(1L);
        when(setupGearRepository.findBySetupIdOrderByPositionOrderAsc(1L)).thenReturn(Collections.emptyList());
        when(setupStyleRepository.findBySetupId(1L)).thenReturn(Collections.emptyList());

        SetupResponse response = setupService.updateSetup(1L, updateRequest);

        assertNotNull(response);
        assertEquals("Updated Blues Setup", response.getName());
        verify(setupGearRepository).deleteBySetupId(1L);
        verify(setupStyleRepository).deleteBySetupId(1L);
    }

    @Test
    void deleteSetup_Success() {
        when(setupRepository.existsById(1L)).thenReturn(true);
        doNothing().when(setupGearRepository).deleteBySetupId(1L);
        doNothing().when(setupStyleRepository).deleteBySetupId(1L);
        doNothing().when(setupRepository).deleteById(1L);

        assertDoesNotThrow(() -> setupService.deleteSetup(1L));

        verify(setupGearRepository).deleteBySetupId(1L);
        verify(setupStyleRepository).deleteBySetupId(1L);
        verify(setupRepository).deleteById(1L);
    }

    @Test
    void deleteSetup_ThrowsException_WhenNotFound() {
        when(setupRepository.existsById(1L)).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            setupService.deleteSetup(1L);
        });

        assertTrue(exception.getMessage().contains("Setup not found"));
        verify(setupRepository, never()).deleteById(1L);
    }

    @Test
    void toggleFavorite_Success() {
        when(setupRepository.findById(1L)).thenReturn(Optional.of(testSetup));
        when(setupRepository.save(any(Setup.class))).thenReturn(testSetup);
        when(setupGearRepository.findBySetupIdOrderByPositionOrderAsc(1L)).thenReturn(Collections.emptyList());
        when(setupStyleRepository.findBySetupId(1L)).thenReturn(Collections.emptyList());

        SetupResponse response = setupService.toggleFavorite(1L);

        assertNotNull(response);
        verify(setupRepository).save(any(Setup.class));
    }
}

