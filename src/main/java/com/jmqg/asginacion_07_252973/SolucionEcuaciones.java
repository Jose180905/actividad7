/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jmqg.asginacion_07_252973;

import java.util.ArrayList;
import java.util.List;

public class SolucionEcuaciones {

    private List<double[][]> listaMatrices;
    private List<String> listaDescripciones;

    public SolucionEcuaciones() {
        listaMatrices = new ArrayList<>();
        listaDescripciones = new ArrayList<>();
    }

    public List<double[][]> obtenerMatrices() {
        return listaMatrices;
    }

    public List<String> obtenerDescripciones() {
        return listaDescripciones;
    }

    public double[] eliminacionGauss(double[][] matrizOriginal) {
        listaMatrices.clear();
        listaDescripciones.clear();

        int n = matrizOriginal.length;
        double[][] matriz = copiarMatriz(matrizOriginal);
        double[] solucion = new double[n];

        registrarPaso(matriz, "Matriz inicial");

        for (int columna = 0; columna < n - 1; columna++) {
            realizarPivoteo(matriz, columna);
            registrarPaso(matriz, "Pivoteo en columna " + (columna + 1));

            for (int fila = columna + 1; fila < n; fila++) {
                double coef = matriz[fila][columna] / matriz[columna][columna];
                for (int k = columna; k <= n; k++) {
                    matriz[fila][k] -= coef * matriz[columna][k];
                }
            }

            registrarPaso(matriz, "Eliminación hacia adelante en columna " + (columna + 1));
        }

        for (int i = n - 1; i >= 0; i--) {
            double suma = 0;
            for (int j = i + 1; j < n; j++) {
                suma += matriz[i][j] * solucion[j];
            }
            solucion[i] = (matriz[i][n] - suma) / matriz[i][i];
        }

        registrarPaso(matriz, "Sustitución hacia atrás (solución final)");
        return solucion;
    }

    public double[] gaussJordan(double[][] matrizOriginal) {
        listaMatrices.clear();
        listaDescripciones.clear();

        int n = matrizOriginal.length;
        double[][] matriz = copiarMatriz(matrizOriginal);
        registrarPaso(matriz, "Matriz inicial");

        for (int fila = 0; fila < n; fila++) {
            realizarPivoteo(matriz, fila);

            double pivote = matriz[fila][fila];
            for (int col = 0; col <= n; col++) {
                matriz[fila][col] /= pivote;
            }
            registrarPaso(matriz, "Normalizar fila " + (fila + 1));

            for (int otraFila = 0; otraFila < n; otraFila++) {
                if (otraFila != fila) {
                    double factor = matriz[otraFila][fila];
                    for (int col = 0; col <= n; col++) {
                        matriz[otraFila][col] -= factor * matriz[fila][col];
                    }
                }
            }

            registrarPaso(matriz, "Eliminación columna " + (fila + 1));
        }

        double[] solucion = new double[n];
        for (int i = 0; i < n; i++) {
            solucion[i] = matriz[i][n];
        }
        registrarPaso(matriz, "Solución final");

        return solucion;
    }

    private void realizarPivoteo(double[][] matriz, int columna) {
        int n = matriz.length;
        int filaMax = columna;

        for (int fila = columna + 1; fila < n; fila++) {
            if (Math.abs(matriz[fila][columna]) > Math.abs(matriz[filaMax][columna])) {
                filaMax = fila;
            }
        }

        if (filaMax != columna) {
            double[] tmp = matriz[columna];
            matriz[columna] = matriz[filaMax];
            matriz[filaMax] = tmp;
        }
    }

    private double[][] copiarMatriz(double[][] matriz) {
        int filas = matriz.length;
        int cols = matriz[0].length;
        double[][] copia = new double[filas][cols];
        for (int i = 0; i < filas; i++) {
            System.arraycopy(matriz[i], 0, copia[i], 0, cols);
        }
        return copia;
    }

private void registrarPaso(double[][] matriz, String descripcion) {
    if (matriz == null || matriz.length == 0) {
        listaMatrices.add(new double[0][0]);
    } else {
        listaMatrices.add(copiarMatriz(matriz));
    }
    listaDescripciones.add(descripcion);
}
    
public double[] metodoGaussSeidel(double[][] matrizOriginal, double tolerancia, int iterMax) {
    listaMatrices.clear();
    listaDescripciones.clear();

    int n = matrizOriginal.length;
    double[][] matriz = copiarMatriz(matrizOriginal);
    double[] x = new double[n]; // Aproximaciones actuales
    double[] xPrevio = new double[n]; // Aproximaciones anteriores

    // Inicializamos en 0
    for (int i = 0; i < n; i++) {
        x[i] = 0;
    }

    boolean convergencia = false;
    int iter = 0;

    while (!convergencia && iter < iterMax) {
        iter++;
        System.arraycopy(x, 0, xPrevio, 0, n);

        for (int i = 0; i < n; i++) {
            double suma = matriz[i][n];
            for (int j = 0; j < n; j++) {
                if (j != i) {
                    suma -= matriz[i][j] * x[j];
                }
            }
            if (matriz[i][i] == 0) {
                throw new ArithmeticException("Coeficiente diagonal cero en la fila " + (i + 1));
            }
            x[i] = suma / matriz[i][i];
        }

        // Calcular errores y registrar iteración
        double[][] estado = new double[1][n * 2]; // columnas: x y errores
        double maxError = 0;

        for (int i = 0; i < n; i++) {
            double error = Math.abs((x[i] - xPrevio[i]) / (x[i] == 0 ? 1 : x[i]));
            estado[0][i] = x[i];
            estado[0][i + n] = error;
            if (error > maxError) {
                maxError = error;
            }
        }

        registrarPaso(estado, "Iteración " + iter + " - Error máximo: " + String.format("%.6f", maxError));

        if (maxError < tolerancia) {
            convergencia = true;
        }
    }

    if (!convergencia) {
        registrarPaso(null, "El método no convergió tras " + iterMax + " iteraciones.");
    } else {
        registrarPaso(null, "Solución final alcanzada en " + iter + " iteraciones.");
    }

    return x;
    }
}