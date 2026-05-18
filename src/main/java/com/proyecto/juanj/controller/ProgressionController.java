package com.proyecto.juanj.controller;

import com.proyecto.juanj.model.LevelProgression;
import com.proyecto.juanj.services.ProgressionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progression")
public class ProgressionController {

    private final ProgressionService progressionService;

    public ProgressionController(ProgressionService progressionService) {
        this.progressionService = progressionService;
    }

    @GetMapping
    public List<LevelProgression> list() {
        return progressionService.findAll();
    }

    @GetMapping("/{level}")
    public LevelProgression get(@PathVariable int level) {
        return progressionService.findByLevel(level);
    }
}
