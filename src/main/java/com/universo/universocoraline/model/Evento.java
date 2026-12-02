package com.universo.universocoraline.model;

/**
 *
 * @author User
 */
public class Evento {

    private String descripcion;

    public Evento(String descripcion) {
        this.descripcion = descripcion;
    }

    public void narrar() {
        System.out.println(descripcion);
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}