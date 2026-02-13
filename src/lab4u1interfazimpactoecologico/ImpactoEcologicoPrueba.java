/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4u1interfazimpactoecologico;

import java.util.ArrayList;

/**
 *
 * @author Jorge
 */
public class ImpactoEcologicoPrueba {
    private ArrayList<ImpactoEcologico> listaImpacto;

    public ImpactoEcologicoPrueba() {
        listaImpacto = new ArrayList<>();
    }
    public void addImpacto(ImpactoEcologico Imp){
        listaImpacto.add(Imp);
    }
    public void imprimirImpactoEcologico(){
        for(ImpactoEcologico i: listaImpacto)
        {
            System.out.println("Nombre:"+i.getNombre());
            System.out.println(i.getDatos());
            System.out.println("Impacto Ecologico:"+i.obtenerImpactoEcologico());
        }
    }
    
}
