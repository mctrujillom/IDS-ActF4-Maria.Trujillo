/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.inventario;

/**
 *
 * @author Ceci
 */
public class InventarioApp {

    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        // Polimorfismo: todos son tipo Producto
        Producto p1 = new ProductoElectronico("Laptop", 15000, 10, 24);
        Producto p2 = new ProductoAlimenticio("Manzana", 20, 50, "2026-04-01");
        Producto p3 = new ProductoRopa("Playera", 250, 30, "M");

        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);

        inventario.mostrarInventario();

        // Operaciones
        p1.reducirStock(2);
        p2.agregarStock(10);

        System.out.println("\n=== INVENTARIO ACTUALIZADO ===");
        inventario.mostrarInventario();
    }
}
