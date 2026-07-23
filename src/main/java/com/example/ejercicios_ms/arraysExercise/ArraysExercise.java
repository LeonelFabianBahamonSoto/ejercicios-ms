package com.example.ejercicios_ms.arraysExercise;

import java.util.Arrays;

public class ArraysExercise {
    // Dado int[] nums = {5, 3, 8, 1, 9, 2}, encuentra el máximo y el mínimo sin usar Arrays.sort().
    public int encontrarValorMaximo(int[] arrayNumbers) {
        int myNumber = arrayNumbers[0];

        for(int currentNumber : arrayNumbers) {
            if(currentNumber > myNumber)
                myNumber = currentNumber;
        }

        return myNumber;
    }

    // Dado int[] nums = {5, 3, 8, 1, 9, 2}, encuentra el máximo y el mínimo sin usar Arrays.sort().
    public int encontrarValorMaxConSort(int[] arrayNumbers) {
        Arrays.sort(arrayNumbers);
        int myNumber = arrayNumbers[(arrayNumbers.length -1)];

        return myNumber;
    }

    // Crea una matriz int[3][3] y llénala con números aleatorios; calcula la suma de cada fila y cada columna.
    public void crearMatrizDeTres() {
        int[][] myArray = new int[3][3];

        // 1. Llenar la matriz con números aleatorios
        for(int fila = 0; fila < 3; fila++) {
            // System.out.println("FILA: " + fila);
            for(int col = 0; col < 3; col++) {
                // System.out.println("Columna: " + col);
                myArray[fila][col] = (int)(Math.random() * 9) + 2;
            }
        }

        // Imprimir los datos
        for(int fila = 0; fila < 3; fila++) {
            System.out.println("Array: " + Arrays.toString((myArray[fila])) );
        }

        // 3. Sumar filas
        System.out.println("\nSuma de cada fila:");
        for (int fila = 0; fila < 3; fila++) {
            int sumaFila = 0;
            for (int col = 0; col < 3; col++) {
                sumaFila += myArray[fila][col];
            }
            System.out.println("Fila " + fila + ": " + sumaFila);
        }

        // 4. Sumar columnas
        System.out.println("\nSuma de cada columna:");
        for (int col = 0; col < 3; col++) {
            int sumaCol = 0;
            for (int fila = 0; fila < 3; fila++) {
                sumaCol += myArray[fila][col];
            }
            System.out.println("Columna " + col + ": " + sumaCol);
        }
    }
}
