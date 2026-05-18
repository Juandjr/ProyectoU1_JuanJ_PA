package com.proyecto.juanj.services;

import com.proyecto.juanj.exception.ResourceNotFoundException;
import com.proyecto.juanj.model.CreateRoleRequest;
import com.proyecto.juanj.model.Role;
import com.proyecto.juanj.model.Skill;
import com.proyecto.juanj.repository.RoleRepository;
import com.proyecto.juanj.repository.SkillRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class RoleService {

    private final RoleRepository roleRepository;
    private final SkillRepository skillRepository;

    public RoleService(RoleRepository roleRepository, SkillRepository skillRepository) {
        this.roleRepository = roleRepository;
        this.skillRepository = skillRepository;
    }

    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    public Role findById(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + id));
    }

    public Role createRole(CreateRoleRequest request) {
        Role role = new Role(request.getName(), request.getDescription(), request.getBaseHealth(), request.getBaseMana(), request.getBaseAttack(), request.getBaseDefense());
        role = roleRepository.save(role);
        if (request.getSkillIds() != null) {
            for (Long skillId : request.getSkillIds()) {
                Skill skill = skillRepository.findById(skillId).orElseThrow(() -> new ResourceNotFoundException("Skill not found: " + skillId));
                skill.setClase(role);
                skillRepository.save(skill);
            }
        }
        return role;
    }

    public Role updateRole(Long id, CreateRoleRequest request) {
        Role role = findById(id);
        role.setName(request.getName());
        role.setDescription(request.getDescription());
        role.setHpBase(request.getBaseHealth());
        role.setManaBase(request.getBaseMana());
        role.setAttackBase(request.getBaseAttack());
        role.setDefenseBase(request.getBaseDefense());
        role = roleRepository.save(role);
        if (request.getSkillIds() != null) {
            for (Long skillId : request.getSkillIds()) {
                Skill skill = skillRepository.findById(skillId).orElseThrow(() -> new ResourceNotFoundException("Skill not found: " + skillId));
                skill.setClase(role);
                skillRepository.save(skill);
            }
        }
        return role;
    }

    public void deleteRole(Long id) {
        Role role = findById(id);
        roleRepository.delete(role);
    }

    private Set<Skill> fetchSkills(Set<Long> skillIds) {
        Set<Skill> skills = new HashSet<>();
        for (Long skillId : skillIds) {
            skills.add(skillRepository.findById(skillId).orElseThrow(() -> new ResourceNotFoundException("Skill not found: " + skillId)));
        }
        return skills;
    }
}
