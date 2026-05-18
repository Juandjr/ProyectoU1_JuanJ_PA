package com.proyecto.juanj.controller;

import com.proyecto.juanj.model.CreateCharacterRequest;
import com.proyecto.juanj.model.ExperienceRequest;
import com.proyecto.juanj.model.GameCharacter;
import com.proyecto.juanj.services.CharacterService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/characters")
public class CharacterController {

    private final CharacterService characterService;

    public CharacterController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @GetMapping
    public List<GameCharacter> list() {
        return characterService.findAll();
    }

    @GetMapping("/{id}")
    public GameCharacter get(@PathVariable Long id) {
        return characterService.findById(id);
    }

    @PostMapping
    public ResponseEntity<GameCharacter> create(@Valid @RequestBody CreateCharacterRequest request) {
        return new ResponseEntity<>(characterService.createCharacter(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public GameCharacter update(@PathVariable Long id, @Valid @RequestBody CreateCharacterRequest request) {
        return characterService.updateCharacter(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        characterService.deleteCharacter(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/role/{roleId}")
    public GameCharacter assignRole(@PathVariable Long id, @PathVariable Long roleId) {
        return characterService.assignRole(id, roleId);
    }

    @PostMapping("/{id}/skills/{skillId}")
    public GameCharacter assignSkill(@PathVariable Long id, @PathVariable Long skillId) {
        return characterService.assignSkill(id, skillId);
    }

    @DeleteMapping("/{id}/skills/{skillId}")
    public GameCharacter removeSkill(@PathVariable Long id, @PathVariable Long skillId) {
        return characterService.removeSkill(id, skillId);
    }

    @PostMapping("/{id}/experience")
    public GameCharacter addExperience(@PathVariable Long id, @Valid @RequestBody ExperienceRequest request) {
        return characterService.addExperience(id, request.getAmount());
    }
}
