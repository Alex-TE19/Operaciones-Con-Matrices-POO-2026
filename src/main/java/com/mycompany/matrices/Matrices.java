
package com.mycompany.matrices;

public class Matrices {

    public static void main(String[] args) {

        double[][] matrizA = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        double[][] matrizB = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };

        System.out.println("=== SUMA ===");
        imprimir(sumar(matrizA, matrizB));

        System.out.println("\n=== RESTA ===");
        imprimir(restar(matrizA, matrizB));

        System.out.println("\n=== MULTIPLICACION ===");
        imprimir(multiplicar(matrizA, matrizB));
    }

    public static double[][] sumar(double[][] a, double[][] b) {
        int filas = a.length;
        int columnas = a[0].length;

        double[][] resultado = new double[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                resultado[i][j] = a[i][j] + b[i][j];
            }
        }
        return resultado;
    }

    public static double[][] restar(double[][] a, double[][] b) {
        int filas = a.length;
        int columnas = a[0].length;

        double[][] resultado = new double[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                resultado[i][j] = a[i][j] - b[i][j];
            }
        }
        return resultado;
    }

    public static double[][] multiplicar(double[][] a, double[][] b) {
        int filasA = a.length;
        int columnasA = a[0].length;
        int columnasB = b[0].length;

        double[][] resultado = new double[filasA][columnasB];

        for (int i = 0; i < filasA; i++) {
            for (int j = 0; j < columnasB; j++) {
                for (int k = 0; k < columnasA; k++) {
                    resultado[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return resultado;
    }

    public static void imprimir(double[][] matriz) {
        for (double[] fila : matriz) {
            System.out.print("[ ");
            for (double valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println("]");
        }
    }
}