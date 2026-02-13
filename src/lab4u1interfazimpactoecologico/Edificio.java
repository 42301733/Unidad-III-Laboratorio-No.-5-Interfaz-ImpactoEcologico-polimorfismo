/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4u1interfazimpactoecologico;

/**
 *
 * @author Jorge
 */
public class Edificio implements ImpactoEcologico {

    private String ubicacion;
    private double areaM2;
    private double kwhAnual;
    private double gasAnual;
    private int vidaUtilAnios;
    private double carbonoIncorporadoKgCO2e;

    public Edificio(String ubicacion, double areaM2, double kwhAnual, double gasAnual, int vidaUtilAnios, double carbonoIncorporadoKgCO2e) {
        this.ubicacion = ubicacion;
        this.areaM2 = areaM2;
        this.kwhAnual = kwhAnual;
        this.gasAnual = gasAnual;
        this.vidaUtilAnios = vidaUtilAnios;
        this.carbonoIncorporadoKgCO2e = carbonoIncorporadoKgCO2e;
    }

    /**
     * @return the ubicacion
     */
    public String getUbicacion() {
        return ubicacion;
    }

    /**
     * @param ubicacion the ubicacion to set
     */
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public double obtenerImpactoEcologico() {
        double FE_elec = 0.45;
        double FE_gas = 0.20;
        double carbonoOperacionalAnual;
        double carbonoOperacionalTotal;
        double impactoTotal;

        // Carbono operacional anual
        carbonoOperacionalAnual = (kwhAnual * FE_elec) + (gasAnual * FE_gas);

        // Carbono operacional total durante la vida útil
        carbonoOperacionalTotal = carbonoOperacionalAnual * vidaUtilAnios;

        // Carbono total (operacional + incorporado)
        impactoTotal = carbonoOperacionalTotal + carbonoIncorporadoKgCO2e;

        return impactoTotal;
    }
    @Override
    public String getNombre() {
        return "Edificio";
    }
    @Override
    public String getDatos(){
        return "Ubicacion: "+ubicacion;
    }
}
