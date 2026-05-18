package com.proyecto.juanj.services;

import com.proyecto.juanj.exception.ResourceNotFoundException;
import com.proyecto.juanj.model.CreateSkillRequest;
import com.proyecto.juanj.model.Rarity;
import com.proyecto.juanj.model.Role;
import com.proyecto.juanj.model.Skill;
import com.proyecto.juanj.model.SkillType;
import com.proyecto.juanj.repository.RarityRepository;
import com.proyecto.juanj.repository.RoleRepository;
import com.proyecto.juanj.repository.SkillRepository;
import com.proyecto.juanj.repository.TipoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SkillService {

    private final SkillRepository skillRepository;
    private final TipoRepository tipoRepository;
    private final RarityRepository rarityRepository;
    private final RoleRepository roleRepository;

    public SkillService(SkillRepository skillRepository, TipoRepository tipoRepository, RarityRepository rarityRepository, RoleRepository roleRepository) {
        this.skillRepository = skillRepository;
        this.tipoRepository = tipoRepository;
        this.rarityRepository = rarityRepository;
        this.roleRepository = roleRepository;
    }

    public List<Skill> findAll() {
        return skillRepository.findAll();
    }

    public Skill findById(Long id) {
        return skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found: " + id));
    }

    public Skill createSkill(CreateSkillRequest request) {
        SkillType tipo = tipoRepository.findById(request.getTypeId()).orElseThrow(() -> new ResourceNotFoundException("Skill type not found: " + request.getTypeId()));
        Rarity rareza = rarityRepository.findById(request.getRarityId()).orElseThrow(() -> new ResourceNotFoundException("Skill rarity not found: " + request.getRarityId()));
        Role clase = roleRepository.findById(request.getRoleId()).orElseThrow(() -> new ResourceNotFoundException("Role not found: " + request.getRoleId()));
        Skill skill = new Skill(request.getName(), request.getDescription(), request.getDmg(), request.getCostoMana(), request.getCooldown(), request.getLvlDesbloqueo(), tipo, rareza, clase);
        return skillRepository.save(skill);
    }

    public Skill updateSkill(Long id, CreateSkillRequest request) {
        Skill skill = findById(id);
        skill.setName(request.getName());
        skill.setDescription(request.getDescription());
        skill.setDmg(request.getDmg());
        skill.setManaCost(request.getCostoMana());
        skill.setCooldown(request.getCooldown());
        skill.setRequiredLevel(request.getLvlDesbloqueo());
        skill.setTipo(tipoRepository.findById(request.getTypeId()).orElseThrow(() -> new ResourceNotFoundException("Skill type not found: " + request.getTypeId())));
        skill.setRareza(rarityRepository.findById(request.getRarityId()).orElseThrow(() -> new ResourceNotFoundException("Skill rarity not found: " + request.getRarityId())));
        skill.setClase(roleRepository.findById(request.getRoleId()).orElseThrow(() -> new ResourceNotFoundException("Role not found: " + request.getRoleId())));
        return skillRepository.save(skill);
    }

    public void deleteSkill(Long id) {
        Skill skill = findById(id);
        skillRepository.delete(skill);
    }
}
