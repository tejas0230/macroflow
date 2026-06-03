package com.fitness.macroflow.utils;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.fitness.macroflow.entity.RoleEntity;
import com.fitness.macroflow.repository.RoleRepository;

@Component
public class RoleSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public RoleSeeder(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        createRoleIfNotExists("ROLE_USER");
        createRoleIfNotExists("ROLE_ADMIN");
    }

    private void createRoleIfNotExists(String name) {
        boolean exists = roleRepository.findByName(name).isPresent();

        if (!exists) {
            RoleEntity role = new RoleEntity();
            role.setName(name);
            roleRepository.save(role);
        }
    }
}
