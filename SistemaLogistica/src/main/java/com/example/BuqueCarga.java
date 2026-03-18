package com.example;

public class BuqueCarga extends Transporte {

    private int cantidadContenedores;

    public BuqueCarga(String id, double combustible, double capacidad, int cantidadContenedores) {
        super(id, combustible, capacidad);
        this.cantidadContenedores = cantidadContenedores;
    }

    public void atracarEnPuerto() {
        System.out.println("El transporte " + getIdTransporte() + " está listo para descarga.");
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Contenedores: " + cantidadContenedores);
    }
}