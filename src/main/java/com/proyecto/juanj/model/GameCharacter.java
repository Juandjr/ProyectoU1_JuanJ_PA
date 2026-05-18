package com.proyecto.juanj.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "personaje")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class GameCharacter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "nickname")
    private String nickname;

    private String description;

    @Min(1)
    @Column(name = "nivel")
    private int level = 1;

    @Min(0)
    @Column(name = "experiencia")
    private long experience = 0;

    @Min(0)
    @Column(name = "hp")
    private int hp = 100;

    @Min(0)
    @Column(name = "mana")
    private int mana = 50;

    @Min(0)
    @Column(name = "ataque")
    private int attack = 10;

    @Min(0)
    @Column(name = "defensa")
    private int defense = 5;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_clase")
    private Role clase;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_guild")
    private Guild guild;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "personaje_habilidades",
            joinColumns = @JoinColumn(name = "personaje_id"),
            inverseJoinColumns = @JoinColumn(name = "habilidad_id")
    )
    private Set<Skill> skills = new HashSet<>();

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    public GameCharacter() {
    }

    public GameCharacter(String nickname, Role clase, Guild guild) {
        this.nickname = nickname;
        this.clase = clase;
        this.guild = guild;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public long getExperience() {
        return experience;
    }

    public void setExperience(long experience) {
        this.experience = experience;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public Role getClase() {
        return clase;
    }

    public void setClase(Role clase) {
        this.clase = clase;
    }

    public Guild getGuild() {
        return guild;
    }

    public void setGuild(Guild guild) {
        this.guild = guild;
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

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
