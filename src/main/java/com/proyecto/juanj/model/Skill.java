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
@Table(name = "habilidades")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "nombre")
    private String name;

    @Column(name = "descripcion")
    private String description;

    @Min(0)
    @Column(name = "dmg")
    private int dmg;

    @Min(0)
    @Column(name = "costo_mana")
    private int manaCost;

    @Min(0)
    private int cooldown;

    @Min(1)
    @Column(name = "lvl_desbloqueo")
    private int requiredLevel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo")
    private SkillType tipo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_rareza")
    private Rarity rareza;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_clase")
    private Role clase;

    @ManyToMany(mappedBy = "skills", fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<GameCharacter> characters = new HashSet<>();

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    public Skill() {
    }

    public Skill(String name, String description, int dmg, int manaCost, int cooldown, int requiredLevel, SkillType tipo, Rarity rareza, Role clase) {
        this.name = name;
        this.description = description;
        this.dmg = dmg;
        this.manaCost = manaCost;
        this.cooldown = cooldown;
        this.requiredLevel = requiredLevel;
        this.tipo = tipo;
        this.rareza = rareza;
        this.clase = clase;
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

    public int getDmg() {
        return dmg;
    }

    public void setDmg(int dmg) {
        this.dmg = dmg;
    }

    public int getManaCost() {
        return manaCost;
    }

    public void setManaCost(int manaCost) {
        this.manaCost = manaCost;
    }

    public int getCooldown() {
        return cooldown;
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }

    public int getRequiredLevel() {
        return requiredLevel;
    }

    public void setRequiredLevel(int requiredLevel) {
        this.requiredLevel = requiredLevel;
    }

    public SkillType getTipo() {
        return tipo;
    }

    public void setTipo(SkillType tipo) {
        this.tipo = tipo;
    }

    public Rarity getRareza() {
        return rareza;
    }

    public void setRareza(Rarity rareza) {
        this.rareza = rareza;
    }

    public Role getClase() {
        return clase;
    }

    public void setClase(Role clase) {
        this.clase = clase;
    }

    public Set<GameCharacter> getCharacters() {
        return characters;
    }

    public void setCharacters(Set<GameCharacter> characters) {
        this.characters = characters;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
