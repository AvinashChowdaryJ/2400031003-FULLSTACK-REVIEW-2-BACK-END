package com.fsad.achievementtracker.config;
import com.fsad.achievementtracker.model.Role;
import com.fsad.achievementtracker.model.User;
import com.fsad.achievementtracker.repository.UserRepository;
import com.fsad.achievementtracker.util.TierUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final UserRepository userRepository;

    @Bean
    CommandLineRunner seedUsers() {
        return args -> {
            userRepository.findByEmail("admin@gmail.com").orElseGet(() ->
                userRepository.save(User.builder()
                    .name("System Admin")
                    .email("admin@gmail.com")
                    .password("admin123")
                    .department("Administration")
                    .role(Role.ADMIN)
                    .points(0)
                    .tier("None")
                    .build())
            );

            userRepository.findByEmail("student@gmail.com").orElseGet(() ->
                userRepository.save(User.builder()
                    .name("Demo Student")
                    .email("student@gmail.com")
                    .password("student123")
                    .department("Computer Science")
                    .role(Role.STUDENT)
                    .points(150)
                    .tier(TierUtil.calculateTier(150))
                    .build())
            );
        };
    }
}
