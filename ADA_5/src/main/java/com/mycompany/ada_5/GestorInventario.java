/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ada_5;

/**
 * Se aplican las reglas de negocio de inventario para calcular precios finales con
 * descuentos, comprobar disponibilidad de stock y generar codigos de lote.
 *
 * @author Juca
 * @version 1.0
 */
public class GestorInventario {

    /**
     * Calcula el precio final aplicando primero el porcentaje de descuento sobre el
     * precio base y, si corresponde, un 5% adicional por cliente frecuente.
     *
     * @param precioBase precio inicial del producto; no puede ser negativo
     * @param porcentajeDescuento descuento porcentual válido en el rango de 0 a 100
     * @param esClienteFrecuente indica si se aplica el beneficio adicional del 5%
     * @return precio final resultante tras aplicar los descuentos correspondientes
     * @throws IllegalArgumentException si {@code precioBase} es menor que 0 o si
     * {@code porcentajeDescuento} está fuera del rango [0, 100]
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100.0);
        double total = precioBase - descuento;
        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Determina si hay existencias suficientes para atender una solicitud valida.
     * Rechaza inventarios negativos o cantidades solicitadas menores o iguales a 0.
     *
     * @param stockActual unidades disponibles actualmente en inventario
     * @param cantidadSolicitada unidades requeridas en la operación
     * @return {@code true} si el stock actual es mayor o igual a la cantidad solicitada
     * con parametros validos; {@code false} en caso contrario
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Construye un código de lote en mayusculas con formato {@code CATEGORIA-NUMERO}
     * a partir de una categoría valida y un número de lote positivo.
     *
     * @param categoria categoría del producto a normalizar
     * @param numero identificador numerico positivo del lote
     * @return código de lote formateado, o {@code null} si la categoría es nula o vacía
     * @throws IllegalArgumentException si {@code numero} es menor o igual a 0
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El numero de lote debe ser mayor que cero");
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}