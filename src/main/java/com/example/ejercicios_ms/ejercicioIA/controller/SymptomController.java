package com.example.ejercicios_ms.ejercicioIA.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ejercicios_ms.ejercicioIA.entities.SymptomRequest;
import com.example.ejercicios_ms.ejercicioIA.entities.SymptomResult;
import com.example.ejercicios_ms.ejercicioIA.services.FhirMappingService;
import com.example.ejercicios_ms.ejercicioIA.services.HarnessValidationService;
import com.example.ejercicios_ms.ejercicioIA.services.PromptService;

@RestController
@RequestMapping("/symptoms")
public class SymptomController {
    private final PromptService promptService;
    private final HarnessValidationService harnessService;
    private final FhirMappingService fhirService;

    public SymptomController(
        PromptService promptService,
        HarnessValidationService harnessService,
        FhirMappingService fhirService
    ){
        this.promptService = promptService;
        this.harnessService = harnessService;
        this.fhirService = fhirService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<String> analyze(@RequestBody SymptomRequest request) throws Exception {
        String llmResponse = promptService.analyzeSymptom(request.getDescription());
        SymptomResult result = harnessService.validar(llmResponse);
        String fhirJson = fhirService.toFhirObservation(result, request.getPatientId());
        return ResponseEntity.ok(fhirJson);
    }
}
