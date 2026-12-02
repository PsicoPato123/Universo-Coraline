package com.universo.universocoraline.controller;
import com.universo.universocoraline.model.Mundo;
import com.universo.universocoraline.service.Universoservice;
import java.util.List;
/**
 *
 * @author User
 */
public class Mundocontroller {
 private Universoservice servicio;
    private Mundo mundo;

    public Mundocontroller() {
        servicio = new Universoservice();
    }

    public Mundocontroller(Mundo mundo) {
        this();
        this.mundo = mundo;
        servicio.agregarMundo(mundo);
    }

    public void agregarMundo(Mundo mundo) {
        servicio.agregarMundo(mundo);
    }

    public List<Mundo> obtenerMundos() {
        return servicio.obtenerMundos();
    }

    public Mundo buscarMundo(int id) {
        return servicio.buscarMundo(id);
    }

    public void explorarMundo() {
        if (mundo != null) {
            mundo.explorar();
        }
    }

    public Mundo getMundo() {
        return mundo;
    }
}