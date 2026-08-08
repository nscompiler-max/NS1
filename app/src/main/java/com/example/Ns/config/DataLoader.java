package com.example.Ns.config;

import com.example.Ns.entity.User;
import com.example.Ns.enums.Role;
import com.example.Ns.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadUsers(UserRepository userRepository,
                                PasswordEncoder passwordEncoder) {

        return args -> {

            createUser(
                    userRepository,
                    passwordEncoder,
                    "NS-2603",
                    "N Satish Kumar",
                    "9014174623",
                    "nsxy09@gmail.com",
                    "Nsatish@8",
                    Role.ADMIN
            );

            createUser(
                    userRepository,
                    passwordEncoder,
                    "NS-2604",
                    "K Harini",
                    "6281360862",
                    "harinireddy04904@gmail.com",
                    "Tharun@33",
                    Role.MANAGER
            );

            createUser(
                    userRepository,
                    passwordEncoder,
                    "NS-2607",
                    "C Ajay Kumar",
                    "9392113523",
                    "chilathotiajaykumar7@gmail.com",
                    "aj@1819",
                    Role.MANAGER
            );

            createUser(
                    userRepository,
                    passwordEncoder,
                    "NS-2601",
                    "K Narendra",
                    "6309435467",
                    "nsxy05@gmail.com",
                    "Ns@udi01",
                    Role.EMPLOYEE
            );

            createUser(
                    userRepository,
                    passwordEncoder,
                    "NS-2609",
                    "Y Naveen Kumar",
                    "6281435742",
                    "royalnaveen988@gmail.com",
                    "ynk@2609",
                    Role.EMPLOYEE
            );

            createUser(
                    userRepository,
                    passwordEncoder,
                    "NS-2611",
                    "I Mani Sankar",
                    "8328257391",
                    "manaisankariragamreddy108@gmail.com",
                    "ims@2611",
                    Role.EMPLOYEE
            );

        };
    }

    private void createUser(UserRepository repository,
                            PasswordEncoder encoder,
                            String userId,
                            String fullName,
                            String mobile,
                            String email,
                            String password,
                            Role role) {

        if (repository.findByUserId(userId).isEmpty()) {

            User user = new User();

            user.setUserId(userId);
            user.setFullName(fullName);
            user.setMobileNumber(mobile);
            user.setEmail(email);
            user.setPassword(encoder.encode(password));
            user.setRole(role);
            user.setActive(true);

            repository.save(user);
        }
    }
}