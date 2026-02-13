/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4u1interfazimpactoecologico;

/**
 *
 * @author Jorge
 */
public class Auto implements ImpactoEcologico {

    private int velocidad;
    private double kmAnual;
    private double consumoPorKm;
    private int vidaUtilAnios;
    private double carbonoFabricacionKgCO2e;
    private double FE_elec;
    private double carbonoOperacionalAnual;

    public Auto(int velocidad, double kmAnual, double consumoPorKm, int vidaUtilAnios, double carbonoFabricacionKgCO2e, double FE_elec, double carbonoOperacionalAnual) {
        this.velocidad = velocidad;
        this.kmAnual = kmAnual;
        this.consumoPorKm = consumoPorKm;
        this.vidaUtilAnios = vidaUtilAnios;
        this.carbonoFabricacionKgCO2e = carbonoFabricacionKgCO2e;
        this.FE_elec = FE_elec;
        this.carbonoOperacionalAnual = carbonoOperacionalAnual;
    }

    /**
     * @return the velocidad
     */
    public int getVelocidad() {
        return velocidad;
    }

    /**
     * @param velocidad the velocidad to set
     */
    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    /**
     * @return the kmAnual
     */
    public double getKmAnual() {
        return kmAnual;
    }

    /**
     * @param kmAnual the kmAnual to set
     */
    public void setKmAnual(double kmAnual) {
        this.kmAnual = kmAnual;
    }

    /**
     * @return the consumoPorKm
     */
    public double getConsumoPorKm() {
        return consumoPorKm;
    }

    /**
     * @param consumoPorKm the consumoPorKm to set
     */
    public void setConsumoPorKm(double consumoPorKm) {
        this.consumoPorKm = consumoPorKm;
    }

    /**
     * @return the vidaUtilAnios
     */
    public int getVidaUtilAnios() {
        return vidaUtilAnios;
    }

    /**
     * @param vidaUtilAnios the vidaUtilAnios to set
     */
    public void setVidaUtilAnios(int vidaUtilAnios) {
        this.vidaUtilAnios = vidaUtilAnios;
    }

    /**
     * @return the carbonoFabricacionKgCO2e
     */
    public double getCarbonoFabricacionKgCO2e() {
        return carbonoFabricacionKgCO2e;
    }

    /**
     * @param carbonoFabricacionKgCO2e the carbonoFabricacionKgCO2e to set
     */
    public void setCarbonoFabricacionKgCO2e(double carbonoFabricacionKgCO2e) {
        this.carbonoFabricacionKgCO2e = carbonoFabricacionKgCO2e;
    }

    /**
     * @return the FE_elec
     */
    public double getFE_elec() {
        return FE_elec;
    }

    /**
     * @param FE_elec the FE_elec to set
     */
    public void setFE_elec(double FE_elec) {
        this.FE_elec = FE_elec;
    }

    /**
     * @return the carbonoOperacionalAnual
     */
    public double getCarbonoOperacionalAnual() {
        return carbonoOperacionalAnual;
    }

    /**
     * @param carbonoOperacionalAnual the carbonoOperacionalAnual to set
     */
    public void setCarbonoOperacionalAnual(double carbonoOperacionalAnual) {
        this.carbonoOperacionalAnual = carbonoOperacionalAnual;
    }

    /**
     * @return the Nombre
     */
    @Override
    public String getNombre() {
        return "Auto";
    }
    
    public int incrementarVelocidad() {
        return velocidad += 10;
    }

    @Override
    public double obtenerImpactoEcologico() {
        double carbonoOperacionalTotal;
        double impactoTotal;
        // Paso 1: Emisiones anuales por uso
        setCarbonoOperacionalAnual(getKmAnual() * getConsumoPorKm() * getFE_elec());
        //Paso 2 Emisiones totales por uso
        carbonoOperacionalTotal = getCarbonoOperacionalAnual() * getVidaUtilAnios();
        //Paso 3 Impacto total del auto
        impactoTotal = getCarbonoFabricacionKgCO2e() + carbonoOperacionalTotal;
        return impactoTotal;
    }
@Override
    public String getDatos(){
        return "Velocidad: "+velocidad;
    }
}
