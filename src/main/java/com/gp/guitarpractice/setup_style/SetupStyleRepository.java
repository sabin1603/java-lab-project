package com.gp.guitarpractice.setup_style;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SetupStyleRepository extends JpaRepository<SetupStyle, Long> {
    List<SetupStyle> findBySetupId(Long setupId);
    List<SetupStyle> findByMusicalStyleId(Long styleId);
    void deleteBySetupId(Long setupId);
}

