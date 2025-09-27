/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package figuras.geometricas;
import Modelo.Circulo;
import Modelo.Cuadrado;
import Modelo.Rectangulo;
import Modelo.TrianguloRectangulo;
import javax.swing.JOptionPane;
/**
 *
 * @author juanj
 */
public class FigurasGeometricas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       

        int opcion;
        do {
            opcion = mostrarMenu();
            ejecutarOpcion(opcion);
        } while (opcion != 7);
         
    }

    private static int mostrarMenu() {
        String menu = "Menú Principal\n"
                + "1. AreaDelcirculo\n"
                + "2. AreaDelTriangulo\n"
                + "3. AreaDelCuadrado\n"
                + "4.AreaDelRectangulo\n"
                + "5.AreaDelTrianguloRectangulo\n"
                +"6.HipotenusaDelRectangulo\n"
                +"7.TipoDeRectangulo\n";
        
        return Integer.parseInt(JOptionPane.showInputDialog(menu));
    }
    private static void ejecutarOpcion(int opcion){
         switch (opcion){
             case 1:
                 AreaDelCirculo();
                 break;
             case 2:
                 AreaDelTriangulo();
                 break;
             case 3:
                 AreaDelCuadrado();
                 break;
             case 4:
                 AreaDelRectangulo();
             case 5:
                 AreaDelTrianguloRectangulo();
             case 6:
                 HipotenusaDelRectangulo();
             case 7:
                 String Tipo=TipoDeRectangulo();
        JOptionPane.showInputDialog("El tipo de rectangulo es:"+Tipo);
           
             default:
                JOptionPane.showMessageDialog(null, "Opción no válida.");
                 
         }
    }
    private static void AreaDelCirculo(){
        
        double radio=Double.parseDouble(JOptionPane.showInputDialog("Ingrese Radio del triangulo"));
       double calcularAreaCirculo=(Math.PI)*(Math.pow(radio, 2));
       double AreaDelCirculo=calcularAreaCirculo;
       double PerimetroCirculo=(Math.PI)*(radio)*2;
       JOptionPane.showInputDialog("El perimetro es:"+PerimetroCirculo);
       JOptionPane.showInputDialog("El area del circulo es:"+AreaDelCirculo);
    }
    private static void AreaDelTriangulo(){
        double base=Double.parseDouble(JOptionPane.showInputDialog("Ingrese la base del trinagulo:"));
        double altura=Double.parseDouble(JOptionPane.showInputDialog("Ingrese Altura Del Triangulo:"));
        double Lado3=Double.parseDouble(JOptionPane.showInputDialog("Ingrese lado3:"));
        double CalcularAreaDelTriangulo=(base)*(altura);
        double AreaDelTriangulo=CalcularAreaDelTriangulo;
        double PerimetroTriangulo=(base)+(altura)+(Lado3);
        JOptionPane.showInputDialog("El perimetro del triangulo es:"+PerimetroTriangulo);  
        JOptionPane.showInputDialog("El area del triangulo es:"+AreaDelTriangulo);  
    }
   private static void AreaDelCuadrado(){
       double longitud=Double.parseDouble(JOptionPane.showInputDialog("Ingrese Longitud Del cuadrado:"));
       double Lado=Double.parseDouble(JOptionPane.showInputDialog("Ingrese lado:"));
       double PerimetroCuadrado=(Lado)*4;
      double CalcularAreaDelCuadrado=(longitud)*4;
      double  AreaDelCuadrado=CalcularAreaDelCuadrado;
      JOptionPane.showInputDialog("El area del cuadrado es:"+AreaDelCuadrado);
      JOptionPane.showInputDialog("El perimetro del triangulo es:"+PerimetroCuadrado);
   }

    private static void AreaDelTrianguloRectangulo(){
        double baseTriangulo=Double.parseDouble(JOptionPane.showInputDialog("Ingrese base del rectangulo:"));
        double alturaTriangulo=Double.parseDouble(JOptionPane.showInputDialog("Ingrese altura del rectangulo:"));
        double c=Double.parseDouble(JOptionPane.showInputDialog("Ingrese lado c:"));
        double CalcularAreaDelTrianguloRectangulo=(baseTriangulo)*(alturaTriangulo)/2;
        double PerimetroTrianguloRectangulo=(baseTriangulo)+(alturaTriangulo)+(c);
        double AreaDelTrianguloRectangulo=CalcularAreaDelTrianguloRectangulo;
        JOptionPane.showInputDialog("El perimetro del trianguloRectangulo es:"+PerimetroTrianguloRectangulo);
        JOptionPane.showInputDialog("El area del trianguloRectangulo es:"+AreaDelTrianguloRectangulo);
    }
    
    private static void AreaDelRectangulo(){
        double base=Double.parseDouble(JOptionPane.showInputDialog("Ingrese base del rectangulo:"));
        double altura=Double.parseDouble(JOptionPane.showInputDialog("Ingrese altura del rectangulo:"));
        double  CalcularAreaDelRectangulo=(base)*(altura);
        double PerimetroRectangulo=(base)+(altura)*2;
        double AreaDelRectangulo=CalcularAreaDelRectangulo;
        JOptionPane.showInputDialog("El area del rectangulo es:"+AreaDelRectangulo); 
        JOptionPane.showInputDialog("El perimetro del Rectangulo es:"+PerimetroRectangulo);
        
    }
       private static void HipotenusaDelRectangulo(){
           double baseTriangulo=Double.parseDouble(JOptionPane.showInputDialog("Ingrese base del rectangulo:"));
        double alturaTriangulo=Double.parseDouble(JOptionPane.showInputDialog("Ingrese altura del rectangulo:"));
        double Hipotenusa= Math.sqrt(Math.pow(baseTriangulo, 2) + Math.pow(alturaTriangulo, 2));
        double HipotenusaDelRectangulo=Hipotenusa;
        JOptionPane.showInputDialog("El area del triangulo es:"+HipotenusaDelRectangulo); 
        
            
        
       }   
       public static String TipoDeRectangulo(){
           double baseTriangulo=Double.parseDouble(JOptionPane.showInputDialog("Ingrese base del rectangulo:"));
        double alturaTriangulo=Double.parseDouble(JOptionPane.showInputDialog("Ingrese altura del rectangulo:"));
        double Hipotenusa= Math.sqrt(Math.pow(baseTriangulo, 2) + Math.pow(alturaTriangulo, 2));
         
           if (baseTriangulo==alturaTriangulo && alturaTriangulo==Hipotenusa){
               return "Equilatero";
               
           } else if (baseTriangulo==alturaTriangulo||baseTriangulo==Hipotenusa||alturaTriangulo==Hipotenusa){
               return "Isoceles";
           }else{
               return"Escaleno";
           }
         
       }
}
