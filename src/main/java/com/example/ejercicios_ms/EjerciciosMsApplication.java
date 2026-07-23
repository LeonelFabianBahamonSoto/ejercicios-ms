package com.example.ejercicios_ms;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.example.ejercicios_ms.arraysExercise.ArraysExercise;
import com.example.ejercicios_ms.colecciones.ColeccionesEjercicios;
import com.example.ejercicios_ms.ejercicioIA.entities.LlmApiProperties;
import com.example.ejercicios_ms.ejerciciosStreams.EjerciciosConStreams;
import com.example.ejercicios_ms.fundamentos.ArrayExercises;

@SpringBootApplication
@EnableConfigurationProperties(LlmApiProperties.class)
public class EjerciciosMsApplication {

	public static void main(String[] args) {
		SpringApplication.run(EjerciciosMsApplication.class, args);

		//PARA ESTRINGS PERO QUEDO MAL NOMBRADO
		// ArrayExercises stringExercises = new ArrayExercises();

		// // Sumar array con For clasico
        // System.out.println("Sumar array con For clasico: " + stringExercises.sumarArray(new int[]{7, 7, 7}));
		// // Sumar array con For clasico Forma II
        // System.out.println("Sumar array con For clasico Forma II: " + stringExercises.sumarArrayFormaII(new int[]{21, 21, 21}));
		// // Explica en un comentario por qué Integer a = 200; Integer b = 200; a == b da false, pero con 100 da true. Compruébalo con código.
		// System.out.println(stringExercises.compareNumbers(200, 200, 100, 100));
		// // Invierte un String sin usar StringBuilder.reverse().
		// System.out.println("Texto salida: " + stringExercises.invertirString("Fabian"));

		//PARA ARRAYS
		// ArraysExercise arrayExercise = new ArraysExercise();

		// System.out.println("Numero mayor del array: " + arrayExercise.encontrarValorMaximo(new int[]{5, 3, 8, 1, 9, 2}));
		// System.out.println("Numero mayor del array con Sort: " + arrayExercise.encontrarValorMaxConSort(new int[]{-5, -3, -8, -1, -9, -2}));
		// arrayExercise.crearMatrizDeTres();

		//PARA STREAM
		// EjerciciosConStreams ejerciciosConStreams = new EjerciciosConStreams();
		// // ejerciciosConStreams.convertirListaMayusculasClasico(List.of("lucas", "toby", "matias", "quintero"));
		// ejerciciosConStreams.convertirListaMayusculasModerna(List.of("lucas", "toby", "matias", "quintero"));
		// ejerciciosConStreams.filtrarNombres(List.of("lucas", "toby", "matias", "quintero"));
		// ejerciciosConStreams.filtrarNombresEmpleados();
		// ejerciciosConStreams.listaEmpleadosPorSueldo();
		// ejerciciosConStreams.ordernarEmpleadosPorSueldo();

		//PARA COLECCIONES
		// ColeccionesEjercicios colecciones = new ColeccionesEjercicios();
		// colecciones.ordenarListaNombres(new ArrayList<String>(List.of("Lucas", "Toby", "Matias", "Quintero")));

	}

}
