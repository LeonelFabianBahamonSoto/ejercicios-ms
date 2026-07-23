package com.example.ejercicios_ms.fundamentos;

public class ArrayExercises {
    public int sumarArray(int[] arrayEntrante) {
        int myFinalNumber = 0;

        for(int i = 0; i < arrayEntrante.length; i++) {
            myFinalNumber = myFinalNumber + arrayEntrante[i];
        }

        return myFinalNumber;
    }

    public int sumarArrayFormaII(int[] arrayEntrante) {
        int currentNumber = 0;

        for(int i : arrayEntrante) {
            currentNumber += i;
        }

        return currentNumber;
    }

    // Explica en un comentario por qué Integer a = 200; Integer b = 200; a == b da false, pero con 100 da true. Compruébalo con código.
    public String compareNumbers(Integer a, Integer b, Integer c, Integer d) {
        String response = "";

        System.out.println("a: " + a + " - b: " + b + " - c: " + c);

        boolean uno = a == b;
        System.out.println("Porque Java no cachea los objetos Integer mayores a [-128, 127]: " + uno);

        boolean dos = a.equals(b);
        System.out.println("a.equals(b) para comparar valores numericos se usa equals: " + dos);

        boolean tres = c == d;
        System.out.println("Resultado 3: " + tres);

        boolean cuatro = "a" == "a";
        System.out.println("Para comparar dos strings si es valido == 4: " + cuatro);


        return response;
    }

    // Invierte un String sin usar StringBuilder.reverse().
    public String invertirString(String texto) {
        System.out.println("Entrada: " + texto);

        // String invertedText = "";

        // String[] letras = texto.split("");
        // Integer numberLetters = letras.length;

        // for(int i = (numberLetters - 1); i >= 0 ; i--) {
        //     invertedText += letras[i];
        // }

        // return invertedText;

        //Mejor solucion que la de arriba:
        StringBuilder resultado = new StringBuilder();

        for (int i = texto.length() - 1; i >= 0; i--) {
            resultado.append(texto.charAt(i));
        }

        return resultado.toString();
    }
}
