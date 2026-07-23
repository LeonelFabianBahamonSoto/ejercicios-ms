package com.example.ejercicios_ms.ejercicioIA.services;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class PromptService {
    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    private final RestClient restClient = RestClient.create();

    public String analyzeSymptom(String descripcion) {
        String prompt = """
            Eres un asistente que clasifica síntomas por urgencia.
            Síntoma reportado: "%s"
            Responde SOLO en JSON con este formato exacto, sin texto adicional:
            { "urgencia": "baja|media|alta", "razon": "..." }
            """.formatted(descripcion);

        // Gemini estructura el body distinto a Anthropic: "contents" -> "parts" -> "text"
        Map<String, Object> body = Map.of(
            "contents", List.of(
                Map.of("parts", List.of(Map.of("text", prompt)))
            ),
            "generationConfig", Map.of("response_mime_type", "application/json")
        );

        return restClient.post()
            .uri(apiUrl)
            .header("x-goog-api-key", apiKey)
            .header("Content-Type", "application/json")
            .body(body)
            .retrieve()
            .body(String.class);


        //Para Claude
        // Map<String, Object> body = Map.of(
        //     "model", "claude-sonnet-4-6",
        //     "max_tokens", 300,
        //     "messages", List.of(Map.of("role", "user", "content", prompt))
        // );

        // return restClient.post()
        //     .header("x-api-key", apiKey)
        //     .header("anthropic-version", "2023-06-01")
        //     .body(body)
        //     .retrieve()
        //     .body(String.class);
    }

}
