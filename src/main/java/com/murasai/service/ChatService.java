package com.murasai.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.murasai.dto.ChatMessageDto;
import com.murasai.dto.ChatRequest;
import com.murasai.dto.ChatResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ChatService {

    private static final String SYSTEM_PROMPT =
            "Ты — MurasAI, умный репетитор LMS. Помогаешь студентам готовиться к экзаменам: "
                    + "объясняешь темы просто, даёшь примеры и короткие планы занятий. Отвечай на языке пользователя.";

    @Value("${app.groq.api-key:}")
    private String groqApiKey;

    @Value("${app.groq.model}")
    private String groqModel;

    private final ObjectMapper objectMapper;
    private final RestClient restClient = RestClient.create();

    public ChatResponse chat(ChatRequest request) {
        if (groqApiKey == null || groqApiKey.isBlank()) {
            return new ChatResponse(
                    "AI-чат временно недоступен: задайте переменную GROQ_API_KEY на сервере."
            );
        }

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "system", "content", SYSTEM_PROMPT));
        for (ChatMessageDto message : request.messages()) {
            messages.add(Map.of("role", message.role(), "content", message.content()));
        }

        Map<String, Object> body = new HashMap<>();
        body.put("model", groqModel);
        body.put("messages", messages);
        body.put("temperature", 0.7);
        body.put("max_tokens", 1024);

        try {
            String responseBody = restClient.post()
                    .uri("https://api.groq.com/openai/v1/chat/completions")
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("Authorization", "Bearer " + groqApiKey)
                    .body(body)
                    .retrieve()
                    .body(String.class);

            JsonNode root = objectMapper.readTree(responseBody);
            String reply = root.path("choices").path(0).path("message").path("content").asText(null);
            if (reply == null || reply.isBlank()) {
                reply = "Извини, я не смог ответить.";
            }
            return new ChatResponse(reply);
        } catch (Exception ex) {
            throw new IllegalStateException("Ошибка API модели", ex);
        }
    }
}
