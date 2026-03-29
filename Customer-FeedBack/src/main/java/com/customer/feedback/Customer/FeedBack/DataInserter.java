package com.customer.feedback.Customer.FeedBack;

import com.customer.feedback.Customer.FeedBack.entity.Feedback;
import com.customer.feedback.Customer.FeedBack.entity.User;
import com.customer.feedback.Customer.FeedBack.repository.FeedbackRepository;
import com.customer.feedback.Customer.FeedBack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInserter implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (userRepository.count() > 0) {
            System.out.println("Data already exists. Skipping initialization...");
            return;
        }

        System.out.println("Initializing sample data...");

        createUserWithFeedbacks();

        System.out.println("Sample data initialization completed!");
    }

    private void createUserWithFeedbacks() {
        // 1. Create User 1 - John Doe
        User user1 = User.builder()
                .username("zaid_patel")
                .email("zaid@gmail.com")
                .password(passwordEncoder.encode("password123"))
                .role("ROLE_USER")
                .build();
        userRepository.save(user1);

        // Feedback for User 1
        List<Feedback> user1Feedbacks = Arrays.asList(
                Feedback.builder()
                        .content("The application is very user-friendly and intuitive. I love the clean interface!")
                        .user(user1)
                        .createdAt(LocalDateTime.now().minusDays(5))
                        .updatedAt(LocalDateTime.now().minusDays(5))
                        .build(),
                Feedback.builder()
                        .content("Would be great to have a dark mode option for night usage.")
                        .user(user1)
                        .createdAt(LocalDateTime.now().minusDays(2))
                        .updatedAt(LocalDateTime.now().minusDays(2))
                        .build()
        );
        feedbackRepository.saveAll(user1Feedbacks);

        User user2 = User.builder()
                .username("jane_smith")
                .email("jane.smith@example.com")
                .password(passwordEncoder.encode("password123"))
                .role("ROLE_USER")
                .build();
        userRepository.save(user2);

        List<Feedback> user2Feedbacks = Arrays.asList(
                Feedback.builder()
                        .content("Excellent customer support! They resolved my issue within hours.")
                        .user(user2)
                        .createdAt(LocalDateTime.now().minusDays(7))
                        .updatedAt(LocalDateTime.now().minusDays(7))
                        .build(),
                Feedback.builder()
                        .content("The new features are great, but the loading time could be improved.")
                        .user(user2)
                        .createdAt(LocalDateTime.now().minusDays(1))
                        .updatedAt(LocalDateTime.now().minusDays(1))
                        .build()
        );
        feedbackRepository.saveAll(user2Feedbacks);

        User admin = User.builder()
                .username("admin")
                .email("admin@feedback.com")
                .password(passwordEncoder.encode("admin123"))
                .role("ROLE_ADMIN")
                .build();
        userRepository.save(admin);

        // Feedback for Admin
        List<Feedback> adminFeedbacks = Arrays.asList(
                Feedback.builder()
                        .content("The admin dashboard provides excellent insights into user feedback patterns.")
                        .user(admin)
                        .createdAt(LocalDateTime.now().minusDays(10))
                        .updatedAt(LocalDateTime.now().minusDays(10))
                        .build(),
                Feedback.builder()
                        .content("Would be helpful to have analytics and reporting features for feedback trends.")
                        .user(admin)
                        .createdAt(LocalDateTime.now().minusDays(3))
                        .updatedAt(LocalDateTime.now().minusDays(3))
                        .build()
        );
        feedbackRepository.saveAll(adminFeedbacks);
    }
}