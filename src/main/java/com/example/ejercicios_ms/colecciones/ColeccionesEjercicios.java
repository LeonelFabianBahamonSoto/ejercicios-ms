package com.example.ejercicios_ms.colecciones;

import java.util.Comparator;
import java.util.List;

public class ColeccionesEjercicios {
    // Dada una List<String> de nombres, ordénala alfabéticamente y luego por longitud de string usando Comparator.
    public void ordenarListaNombres(List<String> nameList) {
        System.out.println("Sin ordenar: " + nameList);

        List<String> ordenados = nameList.stream()
            .sorted(
                Comparator
                    .comparing((String s) -> s)          // orden alfabético
                    .thenComparing(s -> s.length())      // luego por longitud
            )
            .toList();

        System.out.println("Ordenados: " + ordenados);
    }
}
