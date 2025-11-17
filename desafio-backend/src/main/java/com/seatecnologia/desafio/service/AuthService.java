package com.seatecnologia.desafio.service;


import com.seatecnologia.desafio.model.User;
import com.seatecnologia.desafio.model.Role;
import com.seatecnologia.desafio.repository.UserRepository;
import com.seatecnologia.desafio.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Arrays;
import java.util.Optional;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    public User authenticate(String username, String password) {
        System.out.println("=== TENTANDO AUTENTICAR: " + username + " ===");
        
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            System.out.println("Usuário encontrado no BD: " + user.getUsername());
            if (user.getPassword().equals(password)) {
                System.out.println("Senha CORRETA!");
                return user;
            } else {
                System.out.println("Senha INCORRETA!");
            }
        } else {
            System.out.println("Usuário NÃO encontrado no BD: " + username);
        }
        
        System.out.println("=== FALHA NA AUTENTICAÇÃO ===");
        return null;
    }
    
    @PostConstruct
    public void initUsers() {
        System.out.println("=== INICIALIZANDO USUÁRIOS NO BD ===");
        
        try {
            // ✅ CORREÇÃO: Criar roles primeiro
            Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> {
                    Role role = new Role("ROLE_ADMIN");
                    return roleRepository.save(role);
                });
            
            Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> {
                    Role role = new Role("ROLE_USER");
                    return roleRepository.save(role);
                });
            
            // ✅ CORREÇÃO: Usar List<Role> no User
            // Usuário admin (tem ambas as roles)
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword("123456");
                admin.setRoles(Arrays.asList(adminRole, userRole));
                userRepository.save(admin);
                System.out.println("✅ Usuário ADMIN criado");
            } else {
                System.out.println("✅ Usuário ADMIN já existe");
            }
            
            // Usuário padrão (tem apenas ROLE_USER)
            if (userRepository.findByUsername("user").isEmpty()) {
                User user = new User();
                user.setUsername("user");
                user.setPassword("123456");
                user.setRoles(Arrays.asList(userRole));
                userRepository.save(user);
                System.out.println("✅ Usuário USER criado");
            } else {
                System.out.println("✅ Usuário USER já existe");
            }
            
            System.out.println("=== USUÁRIOS INICIALIZADOS COM SUCESSO ===");
        } catch (Exception e) {
            System.out.println("❌ ERRO ao inicializar usuários: " + e.getMessage());
            e.printStackTrace();
        }
    }
}