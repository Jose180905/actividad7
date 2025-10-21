package com.jmqg.asginacion_07_252973;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SolucionEcuaciones {

    private final List<double[][]> matrices = new ArrayList<>();
    private final List<String> descripciones = new ArrayList<>();

    // 🔹 NUEVAS LISTAS para guardar las iteraciones y errores de Gauss–Seidel
    private final List<double[]> iteraciones = new ArrayList<>();
    private final List<double[]> errores = new ArrayList<>();

    public List<double[][]> obtenerMatrices() { return matrices; }
    public List<String> obtenerDescripciones() { return descripciones; }

    // 🔹 NUEVOS MÉTODOS para acceder desde frmSeidel
    public List<double[]> obtenerIteraciones() { return iteraciones; }
    public List<double[]> obtenerErrores() { return errores; }

    public double[] eliminacionGauss(double[][] matriz) {
        matrices.clear();
        descripciones.clear();

        int n = matriz.length;

        for (int k = 0; k < n - 1; k++) {
            for (int i = k + 1; i < n; i++) {
                double factor = matriz[i][k] / matriz[k][k];
                for (int j = k; j <= n; j++) {
                    matriz[i][j] -= factor * matriz[k][j];
                }
            }
            matrices.add(copiarMatriz(matriz));
            descripciones.add("Eliminación en la columna " + (k + 1));
        }

        double[] x = new double[n];
        for (int i = n - 1; i >= 0; i--) {
            double suma = matriz[i][n];
            for (int j = i + 1; j < n; j++) suma -= matriz[i][j] * x[j];
            x[i] = suma / matriz[i][i];
        }

        return x;
    }

    public double[] gaussJordan(double[][] matriz) {
        matrices.clear();
        descripciones.clear();

        int n = matriz.length;

        for (int i = 0; i < n; i++) {
            double pivote = matriz[i][i];
            for (int j = 0; j <= n; j++) matriz[i][j] /= pivote;

            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = matriz[k][i];
                    for (int j = 0; j <= n; j++) matriz[k][j] -= factor * matriz[i][j];
                }
            }

            matrices.add(copiarMatriz(matriz));
            descripciones.add("Normalización y eliminación en fila " + (i + 1));
        }

        double[] x = new double[n];
        for (int i = 0; i < n; i++) x[i] = matriz[i][n];
        return x;
    }

    public double[] metodoGaussSeidel(double[][] matriz, double tolerancia, int iterMax) {
        matrices.clear();
        descripciones.clear();
        iteraciones.clear();
        errores.clear();

        int n = matriz.length;
        double[] x = new double[n];
        double[] xPrevio = new double[n];
        double[] error = new double[n];

        Arrays.fill(x, 0);
        Arrays.fill(xPrevio, 0);

        boolean convergencia = false;
        int iter = 0;

        while (!convergencia && iter < iterMax) {
            iter++;
            for (int i = 0; i < n; i++) {
                double suma = matriz[i][n];
                for (int j = 0; j < n; j++) {
                    if (j != i) suma -= matriz[i][j] * x[j];
                }
                x[i] = suma / matriz[i][i];
            }

            // Calcular errores
            convergencia = true;
            for (int i = 0; i < n; i++) {
                error[i] = Math.abs(x[i] - xPrevio[i]);
                if (error[i] > tolerancia) convergencia = false;
            }

            // Guardar copia de cada iteración y sus errores
            iteraciones.add(Arrays.copyOf(x, n));
            errores.add(Arrays.copyOf(error, n));

            // Guardar también en matrices (para compatibilidad)
            double[][] fila = new double[1][2 * n];
            for (int i = 0; i < n; i++) {
                fila[0][i] = x[i];
                fila[0][i + n] = error[i];
            }
            matrices.add(fila);
            descripciones.add("Iteración " + iter);

            System.arraycopy(x, 0, xPrevio, 0, n);
        }

        if (convergencia)
            descripciones.add("✅ Convergió en " + iter + " iteraciones.");
        else
            descripciones.add("⚠️ No convergió tras " + iterMax + " iteraciones.");

        return x;
    }

    private double[][] copiarMatriz(double[][] original) {
        double[][] copia = new double[original.length][original[0].length];
        for (int i = 0; i < original.length; i++)
            System.arraycopy(original[i], 0, copia[i], 0, original[i].length);
        return copia;
    }
}
