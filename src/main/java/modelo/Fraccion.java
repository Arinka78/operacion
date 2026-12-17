/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author karol
 */
public class Fraccion {
    //Atributos
    public int numerador;
    public int denominador;
    public String tipoFraccion;
    
    //Métodos

    @Override
    public String toString() {
        String res = numerador + "/" + denominador +  "  " +  tipoFraccion;
        return res;
    }
    
    
    
}
