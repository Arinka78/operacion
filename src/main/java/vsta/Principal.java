
package vsta;
import modelo.Fraccion;

public class Principal {
    public static void main(String[] args) {
        Fraccion f1 = new Fraccion ();
        f1.numerador = 3;
        f1.denominador = 5;
        f1.tipoFraccion = "propia";
        
        System.out.println(f1);
        
       Fraccion f2 = new Fraccion();
       f2.numerador = 10;
       f2.denominador = 5;
       f2.tipoFraccion = "propia";
        System.out.println(f2);
        
       
        
    }
    
}
