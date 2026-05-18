package com.proyecto.juanj.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "clase")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "nombre")
    private String name;

    @Column(name = "descripcion")
    private String description;

    @Min(0)
    @Column(name = "hp_base")
    private int hpBase;

    @Min(0)
    @Column(name = "mana_base")
    private int manaBase;

    @Min(0)
    @Column(name = "ataque_base")
    private int attackBase;

    @Min(0)
    @Column(name = "defensa_base")
    private int defenseBase;

    @OneToMany(mappedBy = "clase", fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<Skill> skills = new HashSet<>();

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Role() {
    }

    public Role(String name, String description, int hpBase, int manaBase, int attackBase, int defenseBase) {
        this.name = name;
        this.description = description;
        this.hpBase = hpBase;
        this.manaBase = manaBase;
        this.attackBase = attackBase;
        this.defenseBase = defenseBase;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getHpBase() {
        return hpBase;
    }

    public void setHpBase(int hpBase) {
        this.hpBase = hpBase;
    }

    public int getManaBase() {
        return manaBase;
    }

    public void setManaBase(int manaBase) {
        this.manaBase = manaBase;
    }

    public int getAttackBase() {
        return attackBase;
    }

    public void setAttackBase(int attackBase) {
        this.attackBase = attackBase;
    }

    public int getDefenseBase() {
        return defenseBase;
    }

    public void setDefenseBase(int defenseBase) {
        this.defenseBase = defenseBase;
    }

    public Set<Skill> getSkills() {
        return skills;
    }

    public void setSkills(Set<Skill> skills) {
        this.skills = skills;
    }

    public void addSkill(Skill skill) {
        this.skills.add(skill);
    }

    public void removeSkill(Skill skill) {
        this.skills.remove(skill);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
