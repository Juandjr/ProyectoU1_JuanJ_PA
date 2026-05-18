package com.proyecto.juanj.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class CreateSkillRequest {

    @NotBlank
    private String name;

    private String description;

    @Min(0)
    private int dmg;

    @Min(0)
    private int costoMana;

    @Min(0)
    private int cooldown;

    @Min(1)
    private int lvlDesbloqueo;

    private Long typeId;

    private Long rarityId;

    private Long roleId;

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

    public int getCostoMana() {
        return costoMana;
    }

    public void setCostoMana(int costoMana) {
        this.costoMana = costoMana;
    }

    public int getCooldown() {
        return cooldown;
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }

    public int getLvlDesbloqueo() {
        return lvlDesbloqueo;
    }

    public void setLvlDesbloqueo(int lvlDesbloqueo) {
        this.lvlDesbloqueo = lvlDesbloqueo;
    }

    public Long getTypeId() {
        return typeId;
    }

    public void setTypeId(Long typeId) {
        this.typeId = typeId;
    }

    public Long getRarityId() {
        return rarityId;
    }

    public void setRarityId(Long rarityId) {
        this.rarityId = rarityId;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }
}
