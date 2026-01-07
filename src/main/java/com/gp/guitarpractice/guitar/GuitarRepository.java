package com.gp.guitarpractice.guitar;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuitarRepository extends JpaRepository<Guitar, Long> {
    List<Guitar> findByUserId(Long userId);
    List<Guitar> findByBrandId(Long brandId);
}
