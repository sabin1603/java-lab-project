package com.gp.guitarpractice.guitar;

import com.gp.guitarpractice.brand.Brand;
import com.gp.guitarpractice.brand.BrandRepository;
import com.gp.guitarpractice.user.User;
import com.gp.guitarpractice.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GuitarService {

    private final GuitarRepository guitarRepository;
    private final UserRepository userRepository;
    private final BrandRepository brandRepository;

    public GuitarService(GuitarRepository guitarRepository, UserRepository userRepository, BrandRepository brandRepository) {
        this.guitarRepository = guitarRepository;
        this.userRepository = userRepository;
        this.brandRepository = brandRepository;
    }

    @Transactional
    public GuitarResponse createGuitar(GuitarRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getUserId()));

        Brand brand = brandRepository.findById(request.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + request.getBrandId()));

        Guitar guitar = Guitar.builder()
                .user(user)
                .brand(brand)
                .name(request.getName())
                .model(request.getModel())
                .type(request.getType())
                .pickups(request.getPickups())
                .tuning(request.getTuning())
                .build();

        Guitar savedGuitar = guitarRepository.save(guitar);
        return mapToResponse(savedGuitar);
    }

    @Transactional(readOnly = true)
    public GuitarResponse getGuitarById(Long id) {
        Guitar guitar = guitarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guitar not found with id: " + id));
        return mapToResponse(guitar);
    }

    @Transactional(readOnly = true)
    public List<GuitarResponse> getAllGuitars() {
        return guitarRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GuitarResponse> getGuitarsByUserId(Long userId) {
        return guitarRepository.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public GuitarResponse updateGuitar(Long id, GuitarRequest request) {
        Guitar guitar = guitarRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guitar not found with id: " + id));

        Brand brand = brandRepository.findById(request.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + request.getBrandId()));

        guitar.setBrand(brand);
        guitar.setName(request.getName());
        guitar.setModel(request.getModel());
        guitar.setType(request.getType());
        guitar.setPickups(request.getPickups());
        guitar.setTuning(request.getTuning());

        Guitar updatedGuitar = guitarRepository.save(guitar);
        return mapToResponse(updatedGuitar);
    }

    @Transactional
    public void deleteGuitar(Long id) {
        if (!guitarRepository.existsById(id)) {
            throw new RuntimeException("Guitar not found with id: " + id);
        }
        guitarRepository.deleteById(id);
    }

    private GuitarResponse mapToResponse(Guitar guitar) {
        return GuitarResponse.builder()
                .id(guitar.getId())
                .userId(guitar.getUser().getId())
                .brandId(guitar.getBrand().getId())
                .brandName(guitar.getBrand().getName())
                .name(guitar.getName())
                .model(guitar.getModel())
                .type(guitar.getType())
                .pickups(guitar.getPickups())
                .tuning(guitar.getTuning())
                .build();
    }
}
