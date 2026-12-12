package com.mycompany.calculadoraindicemc.model;

public class RegistroIMC {

    private double peso;
    private double estatura;
    private double imc;
    private String clasificacion;

    public RegistroIMC() {
    }

    public RegistroIMC(double peso, double estatura, double imc, String clasificacion) {
        this.peso = peso;
        this.estatura = estatura;
        this.imc = imc;
        this.clasificacion = clasificacion;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getEstatura() {
        return estatura;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }

    public double getImc() {
        return imc;
    }

    public void setImc(double imc) {
        this.imc = imc;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }
}