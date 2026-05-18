package com.proyecto.juanj.controller;

import com.proyecto.juanj.model.CreateSkillRequest;
import com.proyecto.juanj.model.Skill;
import com.proyecto.juanj.services.SkillService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    @GetMapping
    public List<Skill> list() {
        return skillService.findAll();
    }

    @GetMapping("/{id}")
    public Skill get(@PathVariable Long id) {
        return skillService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Skill> create(@Valid @RequestBody CreateSkillRequest request) {
        return new ResponseEntity<>(skillService.createSkill(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Skill update(@PathVariable Long id, @Valid @RequestBody CreateSkillRequest request) {
        return skillService.updateSkill(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        skillService.deleteSkill(id);
        return ResponseEntity.noContent().build();
    }
}
