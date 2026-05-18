package com.proyecto.juanj.repository;

import com.proyecto.juanj.model.GameCharacter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CharacterRepository extends JpaRepository<GameCharacter, Long> {
}
