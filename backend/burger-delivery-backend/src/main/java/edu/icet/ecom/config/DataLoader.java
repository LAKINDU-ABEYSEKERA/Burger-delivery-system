package edu.icet.ecom.config;

import edu.icet.ecom.entity.Role;
import edu.icet.ecom.entity.User;
import edu.icet.ecom.repository.RoleRepository;
import edu.icet.ecom.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner initData(RoleRepository roleRepository,
                                      UserRepository userRepository,
                                      PasswordEncoder passwordEncoder) {
        return args -> {
            // 1. Create roles if they don't exist
            for (Role.ERole roleName : Role.ERole.values()) {
                if (roleRepository.findByName(roleName).isEmpty()) {
                    Role role = new Role();
                    role.setName(roleName);
                    roleRepository.save(role);
                }
            }

            // 2. Create an admin user if it doesn't exist
            if (userRepository.findByEmail("admin@burger.com").isEmpty()) {
                User admin = new User();
                admin.setEmail("admin@burger.com");
                admin.setPhoneNumber("+1234567890");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setFirstName("Admin");
                admin.setLastName("User");
                admin.setEnabled(true);
                admin.setVerified(true);

                // Assign ROLE_ADMIN
                Role adminRole = roleRepository.findByName(Role.ERole.ROLE_ADMIN)
                        .orElseThrow(() -> new RuntimeException("Admin role not found"));
                admin.setRoles(List.of(adminRole));

                userRepository.save(admin);
            }
        };
    }
}