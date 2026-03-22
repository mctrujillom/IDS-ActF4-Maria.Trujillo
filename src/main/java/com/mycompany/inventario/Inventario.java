/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventario;

/**
 *
 * @author Ceci
 */
import java.util.*;

public class Inventario{
    private List<Producto> productos = new ArrayList<>();
    
    public void agregarProducto(Producto producto) {
        productos.add(producto);
        
    }   
    public void mostrarInventario() {
        System.out.println("\n=== INVENTARIO ===");
        for (Producto p : productos) {
            p.mostrarDetalles(); // POLIMORFISMO
        }
    }
}
