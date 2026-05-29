package com.codereview.backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OpenAiService {

    @Value("${openai.api.key:}")
    private String openAiApiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String OPENAI_URL = "https://api.openai.com/v1/chat/completions";

    public Map<String, Object> analyzeCode(String repositoryContent) {
        Map<String, Object> result = new HashMap<>();

        if (openAiApiKey == null || openAiApiKey.isEmpty()) {
            // Mock result for demonstration when API key is missing
            result.put("analysisResult", "The repository structure looks good. Ensure proper modularity. (Mocked AI Analysis)");
            result.put("securityAlerts", "No high-risk vulnerabilities found. Update dependencies regularly. (Mocked)");
            result.put("complexityScore", 85);
            return result;
        }

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(openAiApiKey);

            String prompt = "Analyze the following repository codebase structure and content. Provide:\n" +
                    "1. Code quality suggestions\n" +
                    "2. Security vulnerability warnings\n" +
                    "3. Complexity score (0-100)\n\n" +
                    "Repository data:\n" + repositoryContent;

            Map<String, Object> message = new HashMap<>();
            message.put("role", "user");
            message.put("content", prompt);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "gpt-3.5-turbo");
            requestBody.put("messages", List.of(message));
            requestBody.put("max_tokens", 500);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(OPENAI_URL, entity, Map.class);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                List<Map<String, Object>> choices = (List<Map<String, Object>>) response.getBody().get("choices");
                if (choices != null && !choices.isEmpty()) {
                    Map<String, Object> msg = (Map<String, Object>) choices.get(0).get("message");
                    String content = (String) msg.get("content");
                    
                    result.put("analysisResult", content);
                    result.put("securityAlerts", "Generated from AI Analysis");
                    result.put("complexityScore", 90); // Hardcoded parsing simplification
                    return result;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        result.put("analysisResult", "AI Analysis failed or rate limited.");
        result.put("securityAlerts", "N/A");
        result.put("complexityScore", 0);
        return result;
    }
}
