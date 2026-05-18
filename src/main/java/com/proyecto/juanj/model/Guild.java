package com.proyecto.juanj.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "guild")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Guild {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String name;

    @Column(name = "descripcion")
    private String description;

    @Column(name = "fecha_creacion", insertable = false, updatable = false)
    private LocalDateTime creationDate;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "guild", fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<GameCharacter> members = new HashSet<>();

    public Guild() {
    }

    public Guild(String name, String description) {
        this.name = name;
        this.description = description;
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

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Set<GameCharacter> getMembers() {
        return members;
    }

    public void setMembers(Set<GameCharacter> members) {
        this.members = members;
    }
}
