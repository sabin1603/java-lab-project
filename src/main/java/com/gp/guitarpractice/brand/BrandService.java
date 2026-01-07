package com.gp.guitarpractice.brand;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BrandService {

    private final BrandRepository brandRepository;

    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @Transactional
    public BrandResponse createBrand(BrandRequest request) {
        if (brandRepository.existsByName(request.getName())) {
            throw new RuntimeException("Brand already exists with name: " + request.getName());
        }

        Brand brand = Brand.builder()
                .name(request.getName())
                .website(request.getWebsite())
                .country(request.getCountry())
                .build();

        Brand savedBrand = brandRepository.save(brand);
        return mapToResponse(savedBrand);
    }

    @Transactional(readOnly = true)
    public BrandResponse getBrandById(Long id) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + id));
        return mapToResponse(brand);
    }

    @Transactional(readOnly = true)
    public List<BrandResponse> getAllBrands() {
        return brandRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public BrandResponse updateBrand(Long id, BrandRequest request) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + id));

        // Check if name is being changed and if new name already exists
        if (!brand.getName().equals(request.getName()) && brandRepository.existsByName(request.getName())) {
            throw new RuntimeException("Brand already exists with name: " + request.getName());
        }

        brand.setName(request.getName());
        brand.setWebsite(request.getWebsite());
        brand.setCountry(request.getCountry());

        Brand updatedBrand = brandRepository.save(brand);
        return mapToResponse(updatedBrand);
    }

    @Transactional
    public void deleteBrand(Long id) {
        if (!brandRepository.existsById(id)) {
            throw new RuntimeException("Brand not found with id: " + id);
        }
        brandRepository.deleteById(id);
    }

    private BrandResponse mapToResponse(Brand brand) {
        return BrandResponse.builder()
                .id(brand.getId())
                .name(brand.getName())
                .website(brand.getWebsite())
                .country(brand.getCountry())
                .build();
    }
}

