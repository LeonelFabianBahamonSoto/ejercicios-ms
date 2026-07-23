package com.example.ejercicios_ms.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
public class Empleado {
    private Integer id;
    private String nombre;
    private String rol;
    private double salario;
}
