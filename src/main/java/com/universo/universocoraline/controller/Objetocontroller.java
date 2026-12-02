package com.universo.universocoraline.controller;
import com.universo.universocoraline.model.Objeto;
import com.universo.universocoraline.service.Objetoservice;
import java.util.List;

/**
 *
 * @author User
 */
public class Objetocontroller {
 private Objetoservice servicio;
    private Objeto objeto;

    public Objetocontroller() {
        servicio = new Objetoservice();
    }

    public Objetocontroller(Objeto objeto) {
        this();
        this.objeto = objeto;
        servicio.agregarObjeto(objeto);
    }

    public void agregarObjeto(Objeto objeto) {
        servicio.agregarObjeto(objeto);
    }

    public List<Objeto> obtenerObjetos() {
        return servicio.obtenerObjetos();
    }

    public void consultarObjeto() {
        if (objeto != null) {
            objeto.mostrarDetalle();
        }
    }

    public Objeto getObjeto() {
        return objeto;
    }
}