package com.universo.universocoraline.model;

/**
 *
 * @author User
 */
public class Humano extends Personaje {

    private String debilidad;
    private String tipoApoyo;
    private String relacion;

    public Humano(String nombre, String personalidad, String habilidad,
                  String debilidad, String tipoApoyo, String relacion) {

        super(nombre, personalidad, habilidad);

        this.debilidad = debilidad;
        this.tipoApoyo = tipoApoyo;
        this.relacion = relacion;
    }

    public String getDebilidad() {
        return debilidad;
    }

    public void setDebilidad(String debilidad) {
        this.debilidad = debilidad;
    }

    public String getTipoApoyo() {
        return tipoApoyo;
    }

    public void setTipoApoyo(String tipoApoyo) {
        this.tipoApoyo = tipoApoyo;
    }

    public String getRelacion() {
        return relacion;
    }

    public void setRelacion(String relacion) {
        this.relacion = relacion;
    }
}
