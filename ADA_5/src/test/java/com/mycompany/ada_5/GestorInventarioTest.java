/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.mycompany.ada_5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GestorInventarioTest {

    @Test
    void calcularPrecioFinalDescuentoCeroYClienteFrecuente() {
        GestorInventario gestor = new GestorInventario();
        double precioBase = 200.0;
        double porcentajeDescuento = 0.0;

        double resultado = gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, true);

        assertEquals(190.0, resultado, 0.0001);
    }

    @Test
    void calcularPrecioFinalDescuentoCienPorCiento() {
        GestorInventario gestor = new GestorInventario();

        double resultado = gestor.calcularPrecioFinal(250.0, 100.0, false);

        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void calcularPrecioFinalValoresInvalidosLanzaExcepcion() {
        GestorInventario gestor = new GestorInventario();

        assertThrows(IllegalArgumentException.class, () ->
                gestor.calcularPrecioFinal(-50.0, 10.0, false));
        assertThrows(IllegalArgumentException.class, () ->
                gestor.calcularPrecioFinal(100.0, -1.0, false));
        assertThrows(IllegalArgumentException.class, () ->
                gestor.calcularPrecioFinal(100.0, 105.0, false));
    }

    @Test
    void hayStockSuficienteConStockIgualSolicitadoYCasosLimite() {
        GestorInventario gestor = new GestorInventario();

        boolean exacto = gestor.hayStockSuficiente(10, 10);
        boolean menor = gestor.hayStockSuficiente(5, 10);
        boolean cantidadInvalida = gestor.hayStockSuficiente(10, 0);

        assertTrue(exacto);
        assertFalse(menor);
        assertFalse(cantidadInvalida);
    }

    @Test
    void generarCodigoLoteValidoNuloVacioYNumeroInvalido() {
        GestorInventario gestor = new GestorInventario();

        String codigoValido = gestor.generarCodigoLote("  electronica ", 12);
        String categoriaVacia = gestor.generarCodigoLote("   ", 5);
        String categoriaNula = gestor.generarCodigoLote(null, 5);

        assertEquals("ELECTRONICA-12", codigoValido);
        assertNull(categoriaVacia);
        assertNull(categoriaNula);
        assertThrows(IllegalArgumentException.class, () ->
                gestor.generarCodigoLote("ELECTRONICA", 0));
        assertThrows(IllegalArgumentException.class, () ->
                gestor.generarCodigoLote("ELECTRONICA", -4));
    }
}