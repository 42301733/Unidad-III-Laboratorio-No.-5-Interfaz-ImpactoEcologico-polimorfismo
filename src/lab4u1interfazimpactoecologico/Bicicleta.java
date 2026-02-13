/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4u1interfazimpactoecologico;

/**
 *
 * @author Jorge
 */
public class Bicicleta implements ImpactoEcologico {

    private int rodado;
    private int pedaleo;
    private double distancia;
    private double kmAnual;
    private int vidaUtilAnios;
    private double carbonoFabricacionKgCO2e;
    private double reemplazosMantenimientoKgCO2eAnual;

    public Bicicleta(int rodado, int pedaleo, double distancia, double kmAnual, int vidaUtilAnios, double carbonoFabricacionKgCO2e, double reemplazosMantenimientoKgCO2eAnual) {
        this.rodado = rodado;
        this.pedaleo = pedaleo;
        this.distancia = distancia;
        this.kmAnual = kmAnual;
        this.vidaUtilAnios = vidaUtilAnios;
        this.carbonoFabricacionKgCO2e = carbonoFabricacionKgCO2e;
        this.reemplazosMantenimientoKgCO2eAnual = reemplazosMantenimientoKgCO2eAnual;
    }

    /**
     * @return the rodado
     */
    public int getRodado() {
        return rodado;
    }

    /**
     * @param rodado the rodado to set
     */
    public void setRodado(int rodado) {
        this.rodado = rodado;
    }

    public double calcularDistancia() {

        double metrosPorPedaleo;

        if (rodado <= 20) {
            metrosPorPedaleo = 1.5;
        } else if (rodado <= 26) {
            metrosPorPedaleo = 2.0;
        } else {
            metrosPorPedaleo = 2.3;
        }

        distancia = pedaleo * metrosPorPedaleo;

        return distancia;
    }

    @Override
    public double obtenerImpactoEcologico() {
        double carbonoMantenimientoTotal;
        double impactoTotal;
        //Paso 1 Emisiones por mantenimiento total
        carbonoMantenimientoTotal = reemplazosMantenimientoKgCO2eAnual * vidaUtilAnios;
        //Paso 2 Impacto total bicicleta
        impactoTotal = carbonoFabricacionKgCO2e + carbonoMantenimientoTotal;
        return impactoTotal;
    }
    @Override
    public String getNombre() {
        return "Bicicleta";
    }
    
    @Override
    public String getDatos(){
        return "Rodado: "+rodado;
    }
}
