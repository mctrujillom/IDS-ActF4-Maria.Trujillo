/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventario;

/**
 *
 * @author Ceci
 */
public class ProductoElectronico extends Producto{
    private int garantiaMeses;

    public ProductoElectronico(String nombre, double precio, int stock, int garantiaMeses) {
        super(nombre, precio, stock);
        this.garantiaMeses = garantiaMeses;
    }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("[Electrónico] " + nombre +
                " | Precio: $" + precio +
                " | Stock: " + stock +
                " | Garantía: " + garantiaMeses + " meses");
    }
    
}
