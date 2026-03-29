package com.customer.feedback.Customer.FeedBack.services;

import com.customer.feedback.Customer.FeedBack.dto.FeedbackRequest;
import com.customer.feedback.Customer.FeedBack.dto.FeedbackResponse;
import com.customer.feedback.Customer.FeedBack.entity.Feedback;
import com.customer.feedback.Customer.FeedBack.entity.User;
import com.customer.feedback.Customer.FeedBack.repository.FeedbackRepository;
import com.customer.feedback.Customer.FeedBack.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final UserRepository userRepository;

    public void addFeedback(FeedbackRequest request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Feedback feedback = Feedback.builder()
                .content(request.getContent())
                .user(user)
                .build();

        feedbackRepository.save(feedback);
    }

    public List<FeedbackResponse> getAllFeedback() {
        return feedbackRepository.findAll().stream().map(feedback ->
                FeedbackResponse.builder()
                        .id(feedback.getId())
                        .content(feedback.getContent())
                        .username(feedback.getUser().getUsername())
                        .createdAt(feedback.getCreatedAt())
                        .updatedAt(feedback.getUpdatedAt())
                        .build()
        ).collect(Collectors.toList());
    }

    public void updateFeedback(Long id, FeedbackRequest request) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));

        feedback.setContent(request.getContent());
        feedbackRepository.save(feedback);
    }

    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }

    // Add to FeedbackService.java
    public List<FeedbackResponse> getUserFeedback(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return feedbackRepository.findByUserId(user.getId()).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public Optional<FeedbackResponse> getLatestUserFeedback(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return feedbackRepository.findByUserId(user.getId()).stream()
                .max(Comparator.comparing(Feedback::getCreatedAt))
                .map(this::convertToResponse);
    }

    private FeedbackResponse convertToResponse(Feedback feedback) {
        return FeedbackResponse.builder()
                .id(feedback.getId())
                .content(feedback.getContent())
                .username(feedback.getUser().getUsername())
                .createdAt(feedback.getCreatedAt())
                .updatedAt(feedback.getUpdatedAt())
                .build();
    }
}
