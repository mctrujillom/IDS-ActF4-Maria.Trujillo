/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventario;

/**
 *
 * @author Ceci
 */
public class ProductoRopa extends Producto {
    private String talla;

    public ProductoRopa(String nombre, double precio, int stock, String talla) {
        super(nombre, precio, stock);
        this.talla = talla;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[Ropa] " + nombre +
                " | Precio: $" + precio +
                " | Stock: " + stock +
                " | Talla: " + talla);
    }
    
}
