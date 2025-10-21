/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pruebas;

import com.jmqg.asginacion_07_252973.SolucionEcuaciones;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class frmSeidel extends javax.swing.JFrame {

    private final frmEcuaciones frmPadre;
    private JTable tabla;

    public frmSeidel(frmEcuaciones padre) {
        this.frmPadre = padre;
        initUI();
    }
    
   private void initUI() {
    int n = 20; // número de incógnitas (x1..x20)
    setTitle("Matriz " + n + "x" + (n + 1) + " - Método de Gauss-Seidel");
    setSize(1000, 600);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setLayout(new java.awt.BorderLayout());

    // Crear encabezados
    String[] columnas = new String[n + 1];
    for (int i = 0; i < n; i++) columnas[i] = "x" + (i + 1);
    columnas[n] = "b"; // término independiente

    // Crear modelo con n filas y n+1 columnas
    DefaultTableModel modelo = new DefaultTableModel(columnas, n);
    tabla = new JTable(modelo);
    tabla.setRowHeight(25);

    // Llenar con valores por defecto
    llenarMatrizEjemplo(modelo, n);

    JScrollPane scroll = new JScrollPane(tabla);
    add(scroll, java.awt.BorderLayout.CENTER);

    JButton btnResolver = new JButton("Resolver Gauss-Seidel");
    btnResolver.addActionListener(e -> resolver());
    add(btnResolver, java.awt.BorderLayout.SOUTH);
}
   
   private void llenarMatrizEjemplo(DefaultTableModel modelo, int n) {
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            if (i == j) modelo.setValueAt(10, i, j);      // diagonal principal
            else if (Math.abs(i - j) == 1) modelo.setValueAt(1, i, j); // adyacentes
            else modelo.setValueAt(0, i, j);               // los demás ceros
        }
        modelo.setValueAt(10 + i, i, n); // columna b (término independiente)
    }
}
    
    
 private void resolver() {
    try {
        int filas = 20;
        int columnas = 21;
        double[][] matriz = new double[filas][columnas];

        // Leer valores desde la JTable
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                Object val = tabla.getValueAt(i, j);
                matriz[i][j] = (val == null || val.toString().isEmpty())
                        ? 0.0
                        : Double.parseDouble(val.toString());
            }
        }

        // Resolver con Gauss–Seidel
        SolucionEcuaciones solver = new SolucionEcuaciones();
        double[] resultado = solver.metodoGaussSeidel(matriz, 0.001, 100);

        // Mostrar encabezado
        StringBuilder sb = new StringBuilder();
        sb.append("Método de Gauss–Seidel (20×20)\n\n");

        // Encabezados dinámicos (x1..x20 + ε1..ε20)
        for (int i = 0; i < filas; i++) {
            sb.append(String.format("x%-6d", (i + 1)));
        }
        for (int i = 0; i < filas; i++) {
            sb.append(String.format("ε%-6d", (i + 1)));
        }
        sb.append("\n");
        sb.append("=".repeat(140)).append("\n");

        // Obtener iteraciones desde tu clase de solución
        List<double[]> iteraciones = solver.obtenerIteraciones();
        List<double[]> errores = solver.obtenerErrores();

        // Mostrar cada iteración en columnas
        for (int k = 0; k < iteraciones.size(); k++) {
            double[] x = iteraciones.get(k);
            double[] e = errores.get(k);

            // Variables
            for (double val : x) {
                sb.append(String.format("%-8.4f", val));
            }
            // Errores
            for (double err : e) {
                sb.append(String.format("%-8.4f", err));
            }
            sb.append("\n");
        }

        // Mostrar solución final
        sb.append("\nSolución final:\n");
        for (int i = 0; i < resultado.length; i++) {
            sb.append(String.format("x%d = %.6f\n", (i + 1), resultado[i]));
        }

        frmPadre.mostrarResultadoSeidel(sb.toString());
        dispose();

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
                "Error al leer la matriz o calcular: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
