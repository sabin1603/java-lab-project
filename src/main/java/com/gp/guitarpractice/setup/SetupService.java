package com.gp.guitarpractice.setup;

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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SetupService {

    private final SetupRepository setupRepository;
    private final UserRepository userRepository;
    private final GearRepository gearRepository;
    private final MusicalStyleRepository musicalStyleRepository;
    private final SetupGearRepository setupGearRepository;
    private final SetupStyleRepository setupStyleRepository;

    public SetupService(SetupRepository setupRepository, UserRepository userRepository, GearRepository gearRepository, MusicalStyleRepository musicalStyleRepository, SetupGearRepository setupGearRepository, SetupStyleRepository setupStyleRepository) {
        this.setupRepository = setupRepository;
        this.userRepository = userRepository;
        this.gearRepository = gearRepository;
        this.musicalStyleRepository = musicalStyleRepository;
        this.setupGearRepository = setupGearRepository;
        this.setupStyleRepository = setupStyleRepository;
    }

    @Transactional
    public SetupResponse createSetup(SetupRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getUserId()));

        Setup setup = Setup.builder()
                .user(user)
                .name(request.getName())
                .description(request.getDescription())
                .createdAt(LocalDateTime.now())
                .isFavourite(request.getIsFavourite() != null ? request.getIsFavourite() : false)
                .build();

        Setup savedSetup = setupRepository.save(setup);

        // Save gear items
        if (request.getGearItems() != null) {
            for (SetupRequest.SetupGearItem item : request.getGearItems()) {
                Gear gear = gearRepository.findById(item.getGearId())
                        .orElseThrow(() -> new RuntimeException("Gear not found with id: " + item.getGearId()));

                SetupGear setupGear = SetupGear.builder()
                        .setup(savedSetup)
                        .gear(gear)
                        .positionOrder(item.getPositionOrder())
                        .settingsNotes(item.getSettingsNotes())
                        .build();
                setupGearRepository.save(setupGear);
            }
        }

        // Save styles
        if (request.getStyleIds() != null) {
            for (Long styleId : request.getStyleIds()) {
                MusicalStyle style = musicalStyleRepository.findById(styleId)
                        .orElseThrow(() -> new RuntimeException("Musical style not found with id: " + styleId));

                SetupStyle setupStyle = SetupStyle.builder()
                        .setup(savedSetup)
                        .musicalStyle(style)
                        .build();
                setupStyleRepository.save(setupStyle);
            }
        }

        return getSetupById(savedSetup.getId());
    }

    @Transactional(readOnly = true)
    public SetupResponse getSetupById(Long id) {
        Setup setup = setupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Setup not found with id: " + id));
        return mapToResponse(setup);
    }

    @Transactional(readOnly = true)
    public List<SetupResponse> getAllSetups() {
        return setupRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    @Transactional
    public SetupResponse updateSetup(Long id, SetupRequest request) {
        Setup setup = setupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Setup not found with id: " + id));

        setup.setName(request.getName());
        setup.setDescription(request.getDescription());
        setup.setIsFavourite(request.getIsFavourite() != null ? request.getIsFavourite() : false);

        setupRepository.save(setup);

        // Update gear items - delete old and add new
        setupGearRepository.deleteBySetupId(id);
        if (request.getGearItems() != null) {
            for (SetupRequest.SetupGearItem item : request.getGearItems()) {
                Gear gear = gearRepository.findById(item.getGearId())
                        .orElseThrow(() -> new RuntimeException("Gear not found with id: " + item.getGearId()));

                SetupGear setupGear = SetupGear.builder()
                        .setup(setup)
                        .gear(gear)
                        .positionOrder(item.getPositionOrder())
                        .settingsNotes(item.getSettingsNotes())
                        .build();
                setupGearRepository.save(setupGear);
            }
        }

        // Update styles - delete old and add new
        setupStyleRepository.deleteBySetupId(id);
        if (request.getStyleIds() != null) {
            for (Long styleId : request.getStyleIds()) {
                MusicalStyle style = musicalStyleRepository.findById(styleId)
                        .orElseThrow(() -> new RuntimeException("Musical style not found with id: " + styleId));

                SetupStyle setupStyle = SetupStyle.builder()
                        .setup(setup)
                        .musicalStyle(style)
                        .build();
                setupStyleRepository.save(setupStyle);
            }
        }

        return getSetupById(id);
    }

    @Transactional
    public void deleteSetup(Long id) {
        if (!setupRepository.existsById(id)) {
            throw new RuntimeException("Setup not found with id: " + id);
        }
        setupGearRepository.deleteBySetupId(id);
        setupStyleRepository.deleteBySetupId(id);
        setupRepository.deleteById(id);
    }

    @Transactional
    public SetupResponse toggleFavorite(Long id) {
        Setup setup = setupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Setup not found with id: " + id));
        setup.setIsFavourite(!setup.getIsFavourite());
        setupRepository.save(setup);
        return mapToResponse(setup);
    }

    private SetupResponse mapToResponse(Setup setup) {
        List<SetupGear> setupGears = setupGearRepository.findBySetupIdOrderByPositionOrderAsc(setup.getId());
        List<SetupStyle> setupStyles = setupStyleRepository.findBySetupId(setup.getId());

        List<SetupResponse.SetupGearItemResponse> gearItems = setupGears.stream()
                .map(sg -> SetupResponse.SetupGearItemResponse.builder()
                        .id(sg.getId())
                        .gearId(sg.getGear().getId())
                        .gearName(sg.getGear().getName())
                        .gearType(sg.getGear().getType())
                        .gearModel(sg.getGear().getModel())
                        .positionOrder(sg.getPositionOrder())
                        .settingsNotes(sg.getSettingsNotes())
                        .build())
                .collect(Collectors.toList());

        List<SetupResponse.StyleResponse> styles = setupStyles.stream()
                .map(ss -> SetupResponse.StyleResponse.builder()
                        .id(ss.getMusicalStyle().getId())
                        .styleName(ss.getMusicalStyle().getStyleName())
                        .build())
                .collect(Collectors.toList());

        return SetupResponse.builder()
                .id(setup.getId())
                .userId(setup.getUser().getId())
                .name(setup.getName())
                .description(setup.getDescription())
                .createdAt(setup.getCreatedAt())
                .isFavourite(setup.getIsFavourite())
                .gearItems(gearItems)
                .styles(styles)
                .build();
    }
}
