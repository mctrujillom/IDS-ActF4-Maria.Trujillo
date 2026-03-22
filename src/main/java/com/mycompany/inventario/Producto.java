/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inventario;

/**
 *
 * @author Ceci
 */
public abstract class Producto implements Inventariable {
    protected String nombre;
    protected double precio;
    protected int stock;
    
    public Producto(String nombre, double precio, int stock) {
        this.nombre= nombre;
        this.precio= precio;
        this.stock= stock;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public double getPrecio(){
        return precio;
    }
    
    @Override 
    public void agregarStock(int cantidad){
        stock += cantidad;
    }
    
    @Override
    public void reducirStock(int cantidad){
        if(stock >= cantidad){
            stock -= cantidad;
        } else {
            System.out.println("Stock insuficiente para " + nombre);
        }
    }
    
    @Override
    public int obtenerStock(){
        return stock;
    }
    
    // Método abstracto → POLIMORFISMO
    public abstract void mostrarDetalles();
}
