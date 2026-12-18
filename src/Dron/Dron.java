/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Dron;

/**
 *
 * @author Andres
 */
public class Dron {

    /**
     * @param args the command line arguments
     */
    
     // atributos de la clase dron
    int altura;
    int bateria;
    boolean enVuelo;

    // constructores
    Dron() {
        altura = 0;
        bateria = 100;
        enVuelo = false;
    }
     Dron(int altura, int bateria, boolean enVuelo) {
        this.altura = altura;
        this.bateria = bateria;
        this.enVuelo = enVuelo;
    }
     
     
     

}
