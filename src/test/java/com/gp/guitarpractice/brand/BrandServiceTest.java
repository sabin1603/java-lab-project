package com.gp.guitarpractice.brand;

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
class BrandServiceTest {

    @Mock
    private BrandRepository brandRepository;

    @InjectMocks
    private BrandService brandService;

    private Brand testBrand;
    private BrandRequest testRequest;

    @BeforeEach
    void setUp() {
        testBrand = Brand.builder()
                .id(1L)
                .name("Fender")
                .website("https://www.fender.com")
                .country("USA")
                .build();

        testRequest = BrandRequest.builder()
                .name("Fender")
                .website("https://www.fender.com")
                .country("USA")
                .build();
    }

    @Test
    void createBrand_Success() {
        when(brandRepository.existsByName(anyString())).thenReturn(false);
        when(brandRepository.save(any(Brand.class))).thenReturn(testBrand);

        BrandResponse response = brandService.createBrand(testRequest);

        assertNotNull(response);
        assertEquals("Fender", response.getName());
        assertEquals("https://www.fender.com", response.getWebsite());
        assertEquals("USA", response.getCountry());
        verify(brandRepository).save(any(Brand.class));
    }

    @Test
    void createBrand_ThrowsException_WhenBrandExists() {
        when(brandRepository.existsByName(anyString())).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            brandService.createBrand(testRequest);
        });

        assertTrue(exception.getMessage().contains("Brand already exists"));
        verify(brandRepository, never()).save(any(Brand.class));
    }

    @Test
    void getBrandById_Success() {
        when(brandRepository.findById(1L)).thenReturn(Optional.of(testBrand));

        BrandResponse response = brandService.getBrandById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Fender", response.getName());
    }

    @Test
    void getBrandById_ThrowsException_WhenNotFound() {
        when(brandRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            brandService.getBrandById(1L);
        });

        assertTrue(exception.getMessage().contains("Brand not found"));
    }

    @Test
    void getAllBrands_Success() {
        Brand brand2 = Brand.builder()
                .id(2L)
                .name("Gibson")
                .website("https://www.gibson.com")
                .country("USA")
                .build();

        when(brandRepository.findAll()).thenReturn(Arrays.asList(testBrand, brand2));

        List<BrandResponse> responses = brandService.getAllBrands();

        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals("Fender", responses.get(0).getName());
        assertEquals("Gibson", responses.get(1).getName());
    }

    @Test
    void updateBrand_Success() {
        BrandRequest updateRequest = BrandRequest.builder()
                .name("Fender Updated")
                .website("https://www.fender.com")
                .country("USA")
                .build();

        Brand updatedBrand = Brand.builder()
                .id(1L)
                .name("Fender Updated")
                .website("https://www.fender.com")
                .country("USA")
                .build();

        when(brandRepository.findById(1L)).thenReturn(Optional.of(testBrand));
        when(brandRepository.existsByName("Fender Updated")).thenReturn(false);
        when(brandRepository.save(any(Brand.class))).thenReturn(updatedBrand);

        BrandResponse response = brandService.updateBrand(1L, updateRequest);

        assertNotNull(response);
        assertEquals("Fender Updated", response.getName());
    }

    @Test
    void updateBrand_ThrowsException_WhenNameAlreadyExists() {
        BrandRequest updateRequest = BrandRequest.builder()
                .name("Gibson")
                .website("https://www.fender.com")
                .country("USA")
                .build();

        when(brandRepository.findById(1L)).thenReturn(Optional.of(testBrand));
        when(brandRepository.existsByName("Gibson")).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            brandService.updateBrand(1L, updateRequest);
        });

        assertTrue(exception.getMessage().contains("Brand already exists"));
    }

    @Test
    void deleteBrand_Success() {
        when(brandRepository.existsById(1L)).thenReturn(true);
        doNothing().when(brandRepository).deleteById(1L);

        assertDoesNotThrow(() -> brandService.deleteBrand(1L));

        verify(brandRepository).deleteById(1L);
    }

    @Test
    void deleteBrand_ThrowsException_WhenNotFound() {
        when(brandRepository.existsById(1L)).thenReturn(false);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            brandService.deleteBrand(1L);
        });

        assertTrue(exception.getMessage().contains("Brand not found"));
        verify(brandRepository, never()).deleteById(1L);
    }
}

