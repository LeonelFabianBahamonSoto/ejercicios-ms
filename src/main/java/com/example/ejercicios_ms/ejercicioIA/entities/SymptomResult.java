package com.example.ejercicios_ms.ejercicioIA.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SymptomResult {
    private String urgencia;
    private String razon;
    private boolean requiereRevisionHumana;
}
