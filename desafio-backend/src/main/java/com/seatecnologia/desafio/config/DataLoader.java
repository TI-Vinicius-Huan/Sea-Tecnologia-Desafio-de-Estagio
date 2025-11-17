package com.seatecnologia.desafio.config;

import com.seatecnologia.desafio.model.Role;
import com.seatecnologia.desafio.model.User;
import com.seatecnologia.desafio.repository.RoleRepository;
import com.seatecnologia.desafio.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

//@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        // Criar roles
        Role adminRole = new Role();
        adminRole.setName("ROLE_ADMIN");
        
        Role userRole = new Role();
        userRole.setName("ROLE_USER");
        
        roleRepository.saveAll(Arrays.asList(adminRole, userRole));

        // Criar usuário admin
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword("123456");
        admin.setRoles(Arrays.asList(adminRole, userRole));
        
        userRepository.save(admin);
        
        System.out.println("✅ Dados iniciais carregados com sucesso!");
    }
}