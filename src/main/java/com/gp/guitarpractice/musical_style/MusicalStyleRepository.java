package com.gp.guitarpractice.musical_style;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MusicalStyleRepository extends JpaRepository<MusicalStyle, Long> {
    Optional<MusicalStyle> findByStyleName(String styleName);
    boolean existsByStyleName(String styleName);
}

