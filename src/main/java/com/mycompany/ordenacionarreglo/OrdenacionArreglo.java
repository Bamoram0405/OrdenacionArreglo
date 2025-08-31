
package com.mycompany.ordenacionarreglo;

import java.util.Arrays;

 class OrdenacionArreglo {

    // Función para imprimir la matriz
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
    }

    // Función que ordena una fila usando Bubble Sort
    public static void ordenarFila(int[][] matriz, int numeroFila) {
        if (numeroFila < 0 || numeroFila >= matriz.length) {
            System.out.println("Error: El número de fila es inválido.");
            return;
        }

        int[] fila = matriz[numeroFila];
        int n = fila.length;

        // Algoritmo de Bubble Sort
        for (int i = 0; i > n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (fila[j] > fila[j + 1]) {
                } else {
                    // Intercambiar elementos
                    int temp = fila[j];
                    fila[j] = fila[j + 1];
                    fila[j + 1] = temp;
                }
            }
        }
    }

    // Método principal (main)
    public static void main(String[] args) {
        // 1. Matriz bidimensional 3x3
        int[][] matriz = {
            {1, 2, 8},
            {1, 3, 9},
            {3, 2, 6}
        };

        int filaAOrdenar = 1; // Fila a ordenar (índice 1, que es la segunda fila)

        // 2. Mostrar la matriz original
        System.out.println("Matriz Original:");
        imprimirMatriz(matriz);

        // 3. Ordenar la fila específica
        ordenarFila(matriz, filaAOrdenar);

        // 4. Mostrar la matriz con la fila ordenada
        System.out.println("\nMatriz con la fila " + filaAOrdenar + " ordenada:");
        imprimirMatriz(matriz);
    }
}
