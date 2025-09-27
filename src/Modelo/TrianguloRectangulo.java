/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juanj
 */
public class TrianguloRectangulo {
   private int baseTriangulo;
   private int alturaTriangulo;

    public TrianguloRectangulo(int baseTriangulo, int alturaTriangulo) {
        this.baseTriangulo = baseTriangulo;
        this.alturaTriangulo = alturaTriangulo;
    }

    public int getBaseTriangulo() {
        return baseTriangulo;
    }

    public void setBaseTriangulo(int baseTriangulo) {
        this.baseTriangulo = baseTriangulo;
    }

    public int getAlturaTriangulo() {
        return alturaTriangulo;
    }

    public void setAlturaTriangulo(int alturaTriangulo) {
        this.alturaTriangulo = alturaTriangulo;
    }

    @Override
    public String toString() {
        return "TrianguloRectangulo{" + "baseTriangulo=" + baseTriangulo + ", alturaTriangulo=" + alturaTriangulo + '}';
    }
   
    
}
