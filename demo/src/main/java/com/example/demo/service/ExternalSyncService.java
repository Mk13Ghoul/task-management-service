package com.example.demo.service;

import com.example.demo.entity.Task;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;

@Service
public class ExternalSyncService {

    private static final Logger logger =
            LoggerFactory.getLogger(ExternalSyncService.class);

    private final RestTemplate restTemplate = new RestTemplate();

    @Retryable(maxAttempts = 3)
    public void syncTask(Task task) {

        String url = "http://localhost:3000/external/tasks";

        logger.info("Sending task to external API: {}", task.getId());

        Map<String, Object> payload = new HashMap<>();
        payload.put("taskId", task.getId());
        payload.put("status", task.getStatus());

        ResponseEntity<String> response =
                restTemplate.postForEntity(url, payload, String.class);

        logger.info("External API response: {}", response.getStatusCode());
    }
}