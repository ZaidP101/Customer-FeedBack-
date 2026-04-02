package com.ecom.backend.E_Commerce;


import com.ecom.backend.E_Commerce.entity.Role;
import com.ecom.backend.E_Commerce.entity.User;
import com.ecom.backend.E_Commerce.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initData() {
        return args -> {

            if (userRepository.findByEmail("admin@gmail.com").isEmpty()) {
                User admin = new User();
                admin.setName("Admin");
                admin.setEmail("admin@gmail.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);
            }

            if (userRepository.findByEmail("zaidpatel@gmail.com").isEmpty()) {
                User user = new User();
                user.setName("zaid_patel");
                user.setEmail("zaidpatel@gmail.com");
                user.setPassword(passwordEncoder.encode("user123"));
                user.setRole(Role.USER);

                userRepository.save(user);
            }

            System.out.println("Default users inserted!");
        };
    }
}
