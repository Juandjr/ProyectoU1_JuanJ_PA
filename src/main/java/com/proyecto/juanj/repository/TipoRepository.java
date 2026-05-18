package com.proyecto.juanj.repository;

import com.proyecto.juanj.model.SkillType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoRepository extends JpaRepository<SkillType, Long> {
}
