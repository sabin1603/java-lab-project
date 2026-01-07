package com.gp.guitarpractice.setup_gear;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SetupGearRepository extends JpaRepository<SetupGear, Long> {
    List<SetupGear> findBySetupIdOrderByPositionOrderAsc(Long setupId);
    List<SetupGear> findByGearId(Long gearId);
    void deleteBySetupId(Long setupId);
}

