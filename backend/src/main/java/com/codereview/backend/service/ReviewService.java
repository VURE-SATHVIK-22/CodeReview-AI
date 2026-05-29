package com.codereview.backend.service;

import com.codereview.backend.dto.ReviewRequest;
import com.codereview.backend.dto.ReviewResponse;
import com.codereview.backend.model.Review;
import com.codereview.backend.model.User;
import com.codereview.backend.repository.ReviewRepository;
import com.codereview.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final GithubService githubService;
    private final OpenAiService openAiService;

    public ReviewResponse analyzeRepository(ReviewRequest request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Fetch repository content
        String repoContent = githubService.fetchRepositoryContents(request.getRepositoryUrl());

        // Call AI for analysis
        Map<String, Object> aiResult = openAiService.analyzeCode(repoContent);

        Review review = Review.builder()
                .user(user)
                .repositoryUrl(request.getRepositoryUrl())
                .analysisResult((String) aiResult.get("analysisResult"))
                .securityAlerts((String) aiResult.get("securityAlerts"))
                .complexityScore((Integer) aiResult.get("complexityScore"))
                .build();

        reviewRepository.save(review);

        return mapToResponse(review);
    }

    public List<ReviewResponse> getReviewHistory(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return reviewRepository.findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ReviewResponse mapToResponse(Review review) {
        return ReviewResponse.builder()
                .id(review.getId())
                .repositoryUrl(review.getRepositoryUrl())
                .analysisResult(review.getAnalysisResult())
                .securityAlerts(review.getSecurityAlerts())
                .complexityScore(review.getComplexityScore())
                .createdAt(review.getCreatedAt())
                .build();
    }
}
