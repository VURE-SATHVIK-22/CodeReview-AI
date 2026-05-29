package com.codereview.backend.controller;

import com.codereview.backend.dto.ReviewRequest;
import com.codereview.backend.dto.ReviewResponse;
import com.codereview.backend.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/analyze")
    public ResponseEntity<ReviewResponse> analyzeRepository(@RequestBody ReviewRequest request, Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(reviewService.analyzeRepository(request, username));
    }

    @GetMapping("/history")
    public ResponseEntity<List<ReviewResponse>> getReviewHistory(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(reviewService.getReviewHistory(username));
    }
}
