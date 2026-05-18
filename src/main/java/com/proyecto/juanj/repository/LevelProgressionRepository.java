package com.proyecto.juanj.repository;

import com.proyecto.juanj.model.LevelProgression;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LevelProgressionRepository extends JpaRepository<LevelProgression, Long> {
    Optional<LevelProgression> findByLevel(int level);
}
