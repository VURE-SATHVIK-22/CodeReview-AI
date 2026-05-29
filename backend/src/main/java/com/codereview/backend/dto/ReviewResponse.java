package com.codereview.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponse {
    private Long id;
    private String repositoryUrl;
    private String analysisResult;
    private String securityAlerts;
    private Integer complexityScore;
    private LocalDateTime createdAt;
}
