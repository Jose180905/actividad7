/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.jmqg.asginacion_07_252973;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author josem
 */
public class SolucionEcuacionesTest {
    
    public SolucionEcuacionesTest() {
    }

    /**
     * Test of obtenerMatrices method, of class SolucionEcuaciones.
     */
    @Test
    public void testObtenerMatrices() {
        System.out.println("obtenerMatrices");
        SolucionEcuaciones instance = new SolucionEcuaciones();
        List expResult = null;
        List result = instance.obtenerMatrices();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of obtenerDescripciones method, of class SolucionEcuaciones.
     */
    @Test
    public void testObtenerDescripciones() {
        System.out.println("obtenerDescripciones");
        SolucionEcuaciones instance = new SolucionEcuaciones();
        List<String> expResult = null;
        List<String> result = instance.obtenerDescripciones();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of eliminacionGauss method, of class SolucionEcuaciones.
     */
    @Test
    public void testEliminacionGauss() {
        System.out.println("eliminacionGauss");
        double[][] matrizOriginal = null;
        SolucionEcuaciones instance = new SolucionEcuaciones();
        double[] expResult = null;
        double[] result = instance.eliminacionGauss(matrizOriginal);
        assertArrayEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of gaussJordan method, of class SolucionEcuaciones.
     */
    @Test
    public void testGaussJordan() {
        System.out.println("gaussJordan");
        double[][] matrizOriginal = null;
        SolucionEcuaciones instance = new SolucionEcuaciones();
        double[] expResult = null;
        double[] result = instance.gaussJordan(matrizOriginal);
        assertArrayEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of metodoGaussSeidel method, of class SolucionEcuaciones.
     */
    @Test
    public void testMetodoGaussSeidel() {
        System.out.println("metodoGaussSeidel");
        double[][] matrizOriginal = null;
        double tolerancia = 0.0;
        int iterMax = 0;
        SolucionEcuaciones instance = new SolucionEcuaciones();
        double[] expResult = null;
        double[] result = instance.metodoGaussSeidel(matrizOriginal, tolerancia, iterMax);
        assertArrayEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
