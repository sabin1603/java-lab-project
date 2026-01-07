package com.gp.guitarpractice.gear;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GearRepository extends JpaRepository<Gear, Long> {
    List<Gear> findByUserId(Long userId);
    List<Gear> findByBrandId(Long brandId);
    List<Gear> findByType(String type);
}

