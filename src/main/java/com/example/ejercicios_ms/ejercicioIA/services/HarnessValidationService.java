package com.example.ejercicios_ms.ejercicioIA.services;

import java.util.Set;

import org.springframework.stereotype.Service;

import com.example.ejercicios_ms.ejercicioIA.entities.SymptomResult;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class HarnessValidationService {
    private static final Set<String> URGENCIAS_VALIDAS = Set.of("baja", "media", "alta");
    private final ObjectMapper objectMapper = new ObjectMapper();

    public SymptomResult validar(String jsonRespuestaCrudaLlm) throws Exception {
        String textoJson = extraerTextoDeGemini(jsonRespuestaCrudaLlm);

        SymptomResult result = new ObjectMapper().readValue(textoJson, SymptomResult.class);

        // Regla 1: el modelo debe devolver exactamente el formato esperado
        if (!URGENCIAS_VALIDAS.contains(result.getUrgencia())) {
            throw new Exception("Respuesta del modelo fuera de formato esperado");
        }

        // Regla 2: nunca confiar ciegamente en una urgencia "alta" — requiere revisión humana
        if (result.getUrgencia().equals("alta")) {
            result.setRequiereRevisionHumana(true);
        }

        return result;
    }

    private String extraerTextoDeGemini(String respuestaCruda) throws Exception {
        JsonNode root = objectMapper.readTree(respuestaCruda);
        return root
            .path("candidates").get(0)
            .path("content")
            .path("parts").get(0)
            .path("text")
            .asText();
    }
}
