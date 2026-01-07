package com.gp.guitarpractice.gear;

import com.gp.guitarpractice.brand.Brand;
import com.gp.guitarpractice.brand.BrandRepository;
import com.gp.guitarpractice.user.User;
import com.gp.guitarpractice.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GearService {

    private final GearRepository gearRepository;
    private final UserRepository userRepository;
    private final BrandRepository brandRepository;

    public GearService(GearRepository gearRepository, UserRepository userRepository, BrandRepository brandRepository) {
        this.gearRepository = gearRepository;
        this.userRepository = userRepository;
        this.brandRepository = brandRepository;
    }

    @Transactional
    public GearResponse createGear(GearRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getUserId()));

        Brand brand = brandRepository.findById(request.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + request.getBrandId()));

        Gear gear = Gear.builder()
                .user(user)
                .brand(brand)
                .name(request.getName())
                .type(request.getType())
                .model(request.getModel())
                .build();

        Gear savedGear = gearRepository.save(gear);
        return mapToResponse(savedGear);
    }

    @Transactional(readOnly = true)
    public GearResponse getGearById(Long id) {
        Gear gear = gearRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gear not found with id: " + id));
        return mapToResponse(gear);
    }

    @Transactional(readOnly = true)
    public List<GearResponse> getAllGear() {
        return gearRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GearResponse> getGearByUserId(Long userId) {
        return gearRepository.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public GearResponse updateGear(Long id, GearRequest request) {
        Gear gear = gearRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gear not found with id: " + id));

        Brand brand = brandRepository.findById(request.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + request.getBrandId()));

        gear.setBrand(brand);
        gear.setName(request.getName());
        gear.setType(request.getType());
        gear.setModel(request.getModel());

        Gear updatedGear = gearRepository.save(gear);
        return mapToResponse(updatedGear);
    }

    @Transactional
    public void deleteGear(Long id) {
        if (!gearRepository.existsById(id)) {
            throw new RuntimeException("Gear not found with id: " + id);
        }
        gearRepository.deleteById(id);
    }

    private GearResponse mapToResponse(Gear gear) {
        return GearResponse.builder()
                .id(gear.getId())
                .userId(gear.getUser().getId())
                .brandId(gear.getBrand().getId())
                .brandName(gear.getBrand().getName())
                .name(gear.getName())
                .type(gear.getType())
                .model(gear.getModel())
                .build();
    }
}

