package com.codereview.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpMethod;

import java.util.Map;
import java.util.List;

@Service
public class GithubService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String fetchRepositoryContents(String repoUrl) {
        // e.g., https://github.com/VURE-SATHVIK-22/CodeReview-AI
        // convert to api: https://api.github.com/repos/VURE-SATHVIK-22/CodeReview-AI/contents
        
        try {
            String apiUrl = repoUrl.replace("https://github.com/", "https://api.github.com/repos/") + "/contents";
            
            // This is a naive implementation. In a real world scenario, you would recursively fetch contents
            // and filter out binaries. For this demo, let's just fetch the root and return a mock representation
            // or concatenate code from main files.
            
            // To prevent massive rate limits and complexity, we will return a mocked unified string 
            // of the repo structure and basic contents if possible, or just analyze the URL itself via AI.
            // A true recursive fetch requires a complex tree fetch:
            // GET /repos/{owner}/{repo}/git/trees/main?recursive=1
            
            String treeUrl = repoUrl.replace("https://github.com/", "https://api.github.com/repos/") + "/git/trees/main?recursive=1";
            ResponseEntity<Map> response = restTemplate.getForEntity(treeUrl, Map.class);
            
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                List<Map<String, Object>> tree = (List<Map<String, Object>>) response.getBody().get("tree");
                StringBuilder repoContext = new StringBuilder();
                int count = 0;
                for (Map<String, Object> item : tree) {
                    if ("blob".equals(item.get("type"))) {
                        String path = (String) item.get("path");
                        if (path.endsWith(".java") || path.endsWith(".js") || path.endsWith(".py") || path.endsWith(".cpp")) {
                            repoContext.append("File: ").append(path).append("\n");
                            count++;
                            if (count > 20) break; // Limit to 20 files to avoid huge payloads
                        }
                    }
                }
                return repoContext.toString();
            }
        } catch (Exception e) {
            return "Failed to fetch repository details or empty repository. Fallback to basic analysis.";
        }
        
        return "Repository contains multiple files.";
    }
}
