/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.inventario;

/**
 *
 * @author Ceci
 */
public interface Inventariable {
     void agregarStock(int cantidad);
     void reducirStock(int cantidad);
     int obtenerStock();
}
