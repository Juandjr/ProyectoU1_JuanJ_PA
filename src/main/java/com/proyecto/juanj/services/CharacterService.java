package com.proyecto.juanj.services;

import com.proyecto.juanj.exception.ResourceNotFoundException;
import com.proyecto.juanj.model.CreateCharacterRequest;
import com.proyecto.juanj.model.GameCharacter;
import com.proyecto.juanj.model.Guild;
import com.proyecto.juanj.model.Role;
import com.proyecto.juanj.model.Skill;
import com.proyecto.juanj.repository.CharacterRepository;
import com.proyecto.juanj.repository.GuildRepository;
import com.proyecto.juanj.repository.RoleRepository;
import com.proyecto.juanj.repository.SkillRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class CharacterService {

    private final CharacterRepository characterRepository;
    private final RoleRepository roleRepository;
    private final SkillRepository skillRepository;
    private final GuildRepository guildRepository;
    private final ProgressionService progressionService;

    public CharacterService(CharacterRepository characterRepository, RoleRepository roleRepository, SkillRepository skillRepository, GuildRepository guildRepository, ProgressionService progressionService) {
        this.characterRepository = characterRepository;
        this.roleRepository = roleRepository;
        this.skillRepository = skillRepository;
        this.guildRepository = guildRepository;
        this.progressionService = progressionService;
    }

    public List<GameCharacter> findAll() {
        return characterRepository.findAll();
    }

    public GameCharacter findById(Long id) {
        return characterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Character not found: " + id));
    }

    public GameCharacter createCharacter(CreateCharacterRequest request) {
        if (request.getRoleId() == null) {
            throw new IllegalArgumentException("Role id is required");
        }
        Role role = roleRepository.findById(request.getRoleId()).orElseThrow(() -> new ResourceNotFoundException("Role not found: " + request.getRoleId()));
        Guild guild = request.getGuildId() != null ? guildRepository.findById(request.getGuildId()).orElseThrow(() -> new ResourceNotFoundException("Guild not found: " + request.getGuildId())) : null;

        GameCharacter character = new GameCharacter(request.getNickname(), role, guild);
        character.setDescription(request.getDescription());
        character.setLevel(request.getLevel());
        character.setExperience(request.getExperience());
        character.setHp(request.getHp() > 0 ? request.getHp() : role.getHpBase());
        character.setMana(request.getMana() > 0 ? request.getMana() : role.getManaBase());
        character.setAttack(request.getAttack() > 0 ? request.getAttack() : role.getAttackBase());
        character.setDefense(request.getDefense() > 0 ? request.getDefense() : role.getDefenseBase());

        if (request.getSkillIds() != null) {
            character.setSkills(fetchSkills(request.getSkillIds()));
        }
        return characterRepository.save(character);
    }

    public GameCharacter updateCharacter(Long id, CreateCharacterRequest request) {
        GameCharacter character = findById(id);
        character.setNickname(request.getNickname());
        character.setDescription(request.getDescription());
        character.setLevel(request.getLevel());
        character.setExperience(request.getExperience());
        if (request.getRoleId() != null) {
            Role role = roleRepository.findById(request.getRoleId()).orElseThrow(() -> new ResourceNotFoundException("Role not found: " + request.getRoleId()));
            character.setClase(role);
            character.setHp(request.getHp() > 0 ? request.getHp() : role.getHpBase());
            character.setMana(request.getMana() > 0 ? request.getMana() : role.getManaBase());
            character.setAttack(request.getAttack() > 0 ? request.getAttack() : role.getAttackBase());
            character.setDefense(request.getDefense() > 0 ? request.getDefense() : role.getDefenseBase());
        } else {
            if (request.getHp() > 0) {
                character.setHp(request.getHp());
            }
            if (request.getMana() > 0) {
                character.setMana(request.getMana());
            }
            if (request.getAttack() > 0) {
                character.setAttack(request.getAttack());
            }
            if (request.getDefense() > 0) {
                character.setDefense(request.getDefense());
            }
        }
        if (request.getGuildId() != null) {
            character.setGuild(guildRepository.findById(request.getGuildId()).orElseThrow(() -> new ResourceNotFoundException("Guild not found: " + request.getGuildId())));
        }
        if (request.getSkillIds() != null) {
            character.setSkills(fetchSkills(request.getSkillIds()));
        }
        return characterRepository.save(character);
    }

    public void deleteCharacter(Long id) {
        GameCharacter character = findById(id);
        characterRepository.delete(character);
    }

    public GameCharacter assignRole(Long characterId, Long roleId) {
        GameCharacter character = findById(characterId);
        Role role = roleRepository.findById(roleId).orElseThrow(() -> new ResourceNotFoundException("Role not found: " + roleId));
        character.setClase(role);
        character.setHp(role.getHpBase());
        character.setMana(role.getManaBase());
        character.setAttack(role.getAttackBase());
        character.setDefense(role.getDefenseBase());
        return characterRepository.save(character);
    }

    public GameCharacter assignSkill(Long characterId, Long skillId) {
        GameCharacter character = findById(characterId);
        Skill skill = skillRepository.findById(skillId).orElseThrow(() -> new ResourceNotFoundException("Skill not found: " + skillId));
        if (character.getClase() != null && !skill.getClase().getId().equals(character.getClase().getId())) {
            throw new IllegalArgumentException("Skill does not belong to the current role: " + skill.getName());
        }
        if (character.getLevel() < skill.getRequiredLevel()) {
            throw new IllegalArgumentException("Character level is too low for skill: " + skill.getName());
        }
        character.addSkill(skill);
        return characterRepository.save(character);
    }

    public GameCharacter removeSkill(Long characterId, Long skillId) {
        GameCharacter character = findById(characterId);
        Skill skill = skillRepository.findById(skillId).orElseThrow(() -> new ResourceNotFoundException("Skill not found: " + skillId));
        character.removeSkill(skill);
        return characterRepository.save(character);
    }

    public GameCharacter addExperience(Long characterId, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Experience amount must be positive");
        }
        GameCharacter character = findById(characterId);
        character.setExperience(character.getExperience() + amount);
        while (character.getExperience() >= requiredXp(character.getLevel())) {
            character.setExperience(character.getExperience() - requiredXp(character.getLevel()));
            character.setLevel(character.getLevel() + 1);
        }
        return characterRepository.save(character);
    }

    private int requiredXp(int level) {
        try {
            return progressionService.getXpThresholdForLevel(level);
        } catch (IllegalArgumentException e) {
            return 100 * level * 2;
        }
    }

    private Set<Skill> fetchSkills(Set<Long> skillIds) {
        Set<Skill> skills = new HashSet<>();
        for (Long skillId : skillIds) {
            Skill skill = skillRepository.findById(skillId).orElseThrow(() -> new ResourceNotFoundException("Skill not found: " + skillId));
            skills.add(skill);
        }
        return skills;
    }
}
