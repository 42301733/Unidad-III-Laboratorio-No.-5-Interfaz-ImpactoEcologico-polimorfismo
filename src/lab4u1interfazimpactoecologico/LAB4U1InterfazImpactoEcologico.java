/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab4u1interfazimpactoecologico;


/**
 *
 * @author Jorge
 */
public class LAB4U1InterfazImpactoEcologico {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Crear la lista de arreglos
        ImpactoEcologicoPrueba prueba = new ImpactoEcologicoPrueba();
        //Crear los objetos
        Edificio edificio = new Edificio("CDMX",1000,50000,10000,50,300000);
        Auto auto = new Auto(0,1500,0.08,15,7000,2.31,50000);
        auto.incrementarVelocidad();
        Bicicleta bici = new Bicicleta(5,10,5.3,10000,30,200000,20);
        prueba.addImpacto(edificio);
        prueba.addImpacto(auto);
        prueba.addImpacto(bici);
        prueba.imprimirImpactoEcologico();
    }
}