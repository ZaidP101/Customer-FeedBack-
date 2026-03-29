package com.customer.feedback.Customer.FeedBack.controller;


import com.customer.feedback.Customer.FeedBack.dto.FeedbackRequest;
import com.customer.feedback.Customer.FeedBack.dto.FeedbackResponse;
import com.customer.feedback.Customer.FeedBack.services.FeedbackService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedback")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class FeedbackController {

    private final FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<String> submitFeedback(@Valid @RequestBody FeedbackRequest request, Authentication authentication) {
        feedbackService.addFeedback(request, authentication.getName());
        return ResponseEntity.ok("Feedback submitted successfully");
    }

    @GetMapping("/admin/all")
    public ResponseEntity<List<FeedbackResponse>> getAllFeedback() {
        return ResponseEntity.ok(feedbackService.getAllFeedback());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateFeedback(@PathVariable Long id, @Valid @RequestBody FeedbackRequest request) {
        feedbackService.updateFeedback(id, request);
        return ResponseEntity.ok("Feedback updated successfully");
    }

    @DeleteMapping("/admin/{id}")
    public ResponseEntity<String> deleteFeedback(@PathVariable Long id) {
        feedbackService.deleteFeedback(id);
        return ResponseEntity.ok("Feedback deleted successfully");
    }

    @GetMapping("/my-feedback")
    public ResponseEntity<List<FeedbackResponse>> getUserFeedback(Authentication authentication) {
        List<FeedbackResponse> userFeedback = feedbackService.getUserFeedback(authentication.getName());
        return ResponseEntity.ok(userFeedback);
    }

    @GetMapping("/my-feedback/latest")
    public ResponseEntity<FeedbackResponse> getLatestUserFeedback(Authentication authentication) {
        return feedbackService.getLatestUserFeedback(authentication.getName())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
