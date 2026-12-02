package com.universo.universocoraline.model;

/**
 *
 * @author User
 */

public class Animal extends Personaje {

    private String especie;
    private String compania;
    private String tipo;

    public Animal(String nombre, String personalidad, String habilidad,
                  String especie, String compania, String tipo) {

        super(nombre, personalidad, habilidad);

        this.especie = especie;
        this.compania = compania;
        this.tipo = tipo;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getCompania() {
        return compania;
    }

    public void setCompania(String compania) {
        this.compania = compania;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}

