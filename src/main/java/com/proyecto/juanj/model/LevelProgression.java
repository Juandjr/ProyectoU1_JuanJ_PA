package com.proyecto.juanj.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "level_progression")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class LevelProgression {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(1)
    private int level;

    @Min(0)
    private int xpThreshold;

    private int healthBonus;

    private int manaBonus;

    public LevelProgression() {
    }

    public LevelProgression(int level, int xpThreshold, int healthBonus, int manaBonus) {
        this.level = level;
        this.xpThreshold = xpThreshold;
        this.healthBonus = healthBonus;
        this.manaBonus = manaBonus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getXpThreshold() {
        return xpThreshold;
    }

    public void setXpThreshold(int xpThreshold) {
        this.xpThreshold = xpThreshold;
    }

    public int getHealthBonus() {
        return healthBonus;
    }

    public void setHealthBonus(int healthBonus) {
        this.healthBonus = healthBonus;
    }

    public int getManaBonus() {
        return manaBonus;
    }

    public void setManaBonus(int manaBonus) {
        this.manaBonus = manaBonus;
    }
}
