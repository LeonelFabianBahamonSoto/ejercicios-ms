package com.example.ejercicios_ms.ejercicioIA.entities;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SymptomRequest {

    @NotBlank(message = "El id del paciente es obligatorio")
    private String patientId;

    @NotBlank(message = "La descripción del síntoma es obligatoria")
    private String description;
}