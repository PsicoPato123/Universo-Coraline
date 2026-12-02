package com.universo.universocoraline.controller;
import com.universo.universocoraline.model.Lugar;
import com.universo.universocoraline.service.Lugarservice;
import java.util.List;
/**
 *
 * @author User
 */
public class Lugarcontroller {
 private Lugarservice servicio;
    private Lugar lugar;

    public Lugarcontroller() {
        servicio = new Lugarservice();
    }

    public Lugarcontroller(Lugar lugar) {
        this();
        this.lugar = lugar;
        servicio.agregarLugar(lugar);
    }

    public void agregarLugar(Lugar lugar) {
        servicio.agregarLugar(lugar);
    }

    public List<Lugar> obtenerLugares() {
        return servicio.obtenerLugares();
    }

    public void consultarLugar() {
        if (lugar != null) {
            lugar.mostrarDetalles();
        }
    }

    public Lugar getLugar() {
        return lugar;
    }
}

