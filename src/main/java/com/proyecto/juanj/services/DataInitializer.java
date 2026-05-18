package com.proyecto.juanj.services;

import com.proyecto.juanj.model.CreateCharacterRequest;
import com.proyecto.juanj.model.CreateRoleRequest;
import com.proyecto.juanj.model.CreateSkillRequest;
import com.proyecto.juanj.model.LevelProgression;
import com.proyecto.juanj.model.Guild;
import com.proyecto.juanj.model.Rarity;
import com.proyecto.juanj.model.SkillType;
import com.proyecto.juanj.repository.GuildRepository;
import com.proyecto.juanj.repository.RarityRepository;
import com.proyecto.juanj.repository.TipoRepository;
import com.proyecto.juanj.model.Role;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
public class DataInitializer {

    private final SkillService skillService;
    private final RoleService roleService;
    private final CharacterService characterService;
    private final ProgressionService progressionService;
    private final TipoRepository tipoRepository;
    private final RarityRepository rarityRepository;
    private final GuildRepository guildRepository;

    public DataInitializer(SkillService skillService, RoleService roleService, CharacterService characterService,
                           ProgressionService progressionService, TipoRepository tipoRepository,
                           RarityRepository rarityRepository, GuildRepository guildRepository) {
        this.skillService = skillService;
        this.roleService = roleService;
        this.characterService = characterService;
        this.progressionService = progressionService;
        this.tipoRepository = tipoRepository;
        this.rarityRepository = rarityRepository;
        this.guildRepository = guildRepository;
    }

    @PostConstruct
    public void initializeData() {
        if (tipoRepository.findAll().isEmpty()) {
            tipoRepository.save(new SkillType("Ataque"));
            tipoRepository.save(new SkillType("Defensa"));
            tipoRepository.save(new SkillType("Curacion"));
            tipoRepository.save(new SkillType("Buff"));
            tipoRepository.save(new SkillType("Debuff"));
        }

        if (rarityRepository.findAll().isEmpty()) {
            rarityRepository.save(new Rarity("Comun"));
            rarityRepository.save(new Rarity("Rara"));
            rarityRepository.save(new Rarity("Epica"));
            rarityRepository.save(new Rarity("Legendaria"));
        }

        if (roleService.findAll().isEmpty()) {
            roleService.createRole(createRole("Guerrero", "Especialista en combate cuerpo a cuerpo", 150, 30, 20, 15, null));
            roleService.createRole(createRole("Mago", "Domina la magia elemental", 80, 150, 25, 5, null));
            roleService.createRole(createRole("Arquero", "Ataca a distancia con gran precisión", 100, 60, 18, 8, null));
            roleService.createRole(createRole("Paladin", "Combina ataque y curación", 130, 100, 17, 12, null));
        }

        if (guildRepository.findAll().isEmpty()) {
            guildRepository.save(new Guild("Dragon Slayers", "Gremio dedicado a derrotar dragones"));
            guildRepository.save(new Guild("Shadow Hunters", "Asesinos sigilosos de élite"));
        }

        if (skillService.findAll().isEmpty()) {
            List<SkillType> tipos = tipoRepository.findAll();
            List<Rarity> rarezas = rarityRepository.findAll();
            List<com.proyecto.juanj.model.Role> roles = roleService.findAll();
            SkillType ataqueTipo = tipos.stream().filter(t -> "Ataque".equals(t.getName())).findFirst().orElse(tipos.get(0));
            SkillType curacionTipo = tipos.stream().filter(t -> "Curacion".equals(t.getName())).findFirst().orElse(tipos.get(0));
            Rarity comun = rarezas.stream().filter(r -> "Comun".equals(r.getName())).findFirst().orElse(rarezas.get(0));
            Rarity rara = rarezas.stream().filter(r -> "Rara".equals(r.getName())).findFirst().orElse(rarezas.get(0));
            Rarity epica = rarezas.stream().filter(r -> "Epica".equals(r.getName())).findFirst().orElse(rarezas.get(0));
            Role guerrero = roles.stream().filter(r -> "Guerrero".equals(r.getName())).findFirst().orElse(roles.get(0));
            Role mago = roles.stream().filter(r -> "Mago".equals(r.getName())).findFirst().orElse(roles.get(0));
            Role arquero = roles.stream().filter(r -> "Arquero".equals(r.getName())).findFirst().orElse(roles.get(0));
            Role paladin = roles.stream().filter(r -> "Paladin".equals(r.getName())).findFirst().orElse(roles.get(0));

            skillService.createSkill(createSkill("Golpe Heroico", "Ataque poderoso con espada", 40, 10, 2, 1, ataqueTipo.getId(), comun.getId(), guerrero.getId()));
            skillService.createSkill(createSkill("Bola de Fuego", "Lanza una esfera ígnea", 60, 25, 3, 1, ataqueTipo.getId(), rara.getId(), mago.getId()));
            skillService.createSkill(createSkill("Flecha Precisa", "Disparo certero al enemigo", 45, 15, 2, 1, ataqueTipo.getId(), comun.getId(), arquero.getId()));
            skillService.createSkill(createSkill("Luz Sagrada", "Ataque y curación divina", 55, 20, 3, 2, curacionTipo.getId(), epica.getId(), paladin.getId()));
        }

        if (characterService.findAll().isEmpty()) {
            List<Role> roles = roleService.findAll();
            List<Guild> guilds = guildRepository.findAll();
            Role paladin = roles.stream().filter(r -> "Paladin".equals(r.getName())).findFirst().orElse(roles.get(0));
            Role mago = roles.stream().filter(r -> "Mago".equals(r.getName())).findFirst().orElse(roles.get(0));
            Role arquero = roles.stream().filter(r -> "Arquero".equals(r.getName())).findFirst().orElse(roles.get(0));
            Guild dragonSlayers = guilds.stream().filter(g -> "Dragon Slayers".equals(g.getName())).findFirst().orElse(guilds.get(0));
            Guild shadowHunters = guilds.stream().filter(g -> "Shadow Hunters".equals(g.getName())).findFirst().orElse(guilds.get(0));

            characterService.createCharacter(createCharacter("Arthas", "Caballero sagrado", 10, 5000, 180, 120, 25, 20, paladin.getId(), dragonSlayers.getId(), null));
            characterService.createCharacter(createCharacter("Merlin", "Archimago legendario", 12, 8000, 90, 220, 35, 8, mago.getId(), shadowHunters.getId(), null));
            characterService.createCharacter(createCharacter("Legolas", "Arquero élfico", 9, 4200, 110, 70, 24, 10, arquero.getId(), null, null));
        }

        if (progressionService.findAll().isEmpty()) {
            for (int level = 1; level <= 10; level++) {
                int threshold = 100 + (level - 1) * 50;
                int healthBonus = 10 * level;
                int manaBonus = 5 * level;
                progressionService.save(new LevelProgression(level, threshold, healthBonus, manaBonus));
            }
        }
    }

    private CreateSkillRequest createSkill(String name, String description, int dmg, int costoMana, int cooldown, int lvlDesbloqueo,
                                           Long typeId, Long rarityId, Long roleId) {
        CreateSkillRequest request = new CreateSkillRequest();
        request.setName(name);
        request.setDescription(description);
        request.setDmg(dmg);
        request.setCostoMana(costoMana);
        request.setCooldown(cooldown);
        request.setLvlDesbloqueo(lvlDesbloqueo);
        request.setTypeId(typeId);
        request.setRarityId(rarityId);
        request.setRoleId(roleId);
        return request;
    }

    private CreateRoleRequest createRole(String name, String description, int baseHealth, int baseMana, int baseAttack, int baseDefense, Set<Long> skillIds) {
        CreateRoleRequest request = new CreateRoleRequest();
        request.setName(name);
        request.setDescription(description);
        request.setBaseHealth(baseHealth);
        request.setBaseMana(baseMana);
        request.setBaseAttack(baseAttack);
        request.setBaseDefense(baseDefense);
        request.setSkillIds(skillIds);
        return request;
    }

    private CreateCharacterRequest createCharacter(String nickname, String description, int level, long experience, int hp, int mana,
                                                   int attack, int defense, Long roleId, Long guildId, Set<Long> skillIds) {
        CreateCharacterRequest request = new CreateCharacterRequest();
        request.setNickname(nickname);
        request.setDescription(description);
        request.setLevel(level);
        request.setExperience(experience);
        request.setHp(hp);
        request.setMana(mana);
        request.setAttack(attack);
        request.setDefense(defense);
        request.setRoleId(roleId);
        request.setGuildId(guildId);
        request.setSkillIds(skillIds);
        return request;
    }
}
