package com.proyecto.juanj.services;

import com.proyecto.juanj.model.LevelProgression;
import com.proyecto.juanj.repository.LevelProgressionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProgressionService {

    private final LevelProgressionRepository progressionRepository;

    public ProgressionService(LevelProgressionRepository progressionRepository) {
        this.progressionRepository = progressionRepository;
    }

    public List<LevelProgression> findAll() {
        return progressionRepository.findAll();
    }

    public LevelProgression findByLevel(int level) {
        return progressionRepository.findByLevel(level)
                .orElseThrow(() -> new IllegalArgumentException("No progression rule defined for level: " + level));
    }

    public int getXpThresholdForLevel(int level) {
        return findByLevel(level).getXpThreshold();
    }

    public LevelProgression save(LevelProgression progression) {
        return progressionRepository.save(progression);
    }
}
