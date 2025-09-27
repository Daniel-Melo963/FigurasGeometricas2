/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juanj
 */
public class Cuadrado {
    private double longitud;

    public Cuadrado(int longitud) {
        this.longitud = longitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

   

    @Override
    public String toString() {
        return "Cuadrado{" + "longitud=" + longitud + '}';
    }
    
}
