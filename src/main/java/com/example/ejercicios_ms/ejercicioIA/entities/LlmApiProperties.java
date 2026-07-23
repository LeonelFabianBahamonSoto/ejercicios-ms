package com.example.ejercicios_ms.ejercicioIA.entities;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@ConfigurationProperties(prefix = "llm.api")
public class LlmApiProperties {
    private String key;
    private String url;
}