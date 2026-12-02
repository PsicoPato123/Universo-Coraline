package com.universo.universocoraline.controller;
import com.universo.universocoraline.model.Historia;
import com.universo.universocoraline.service.Historiaservice;
import java.util.List;
/**
 *
 * @author User
 */
public class Historiacontroller {
private Historiaservice servicio;
    private Historia historia;

    public Historiacontroller() {
        servicio = new Historiaservice();
    }

    public Historiacontroller(Historia historia) {
        this();
        this.historia = historia;
        servicio.agregarHistoria(historia);
    }

    public void agregarHistoria(Historia historia) {
        servicio.agregarHistoria(historia);
    }

    public List<Historia> obtenerHistorias() {
        return servicio.obtenerHistorias();
    }

    public Historia buscarHistoria(int id) {
        return servicio.buscarHistoria(id);
    }

    public void consultarHistoria() {
        if (historia != null) {
            historia.mostrarHistoria();
        }
    }

    public Historia getHistoria() {
        return historia;
    }
}