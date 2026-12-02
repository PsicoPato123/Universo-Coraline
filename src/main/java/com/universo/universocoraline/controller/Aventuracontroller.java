package com.universo.universocoraline.controller;
import com.universo.universocoraline.model.Aventura;
import com.universo.universocoraline.service.Aventuraservice;
import java.util.List;
/**
 *
 * @author User
 */
public class Aventuracontroller {
    private Aventuraservice servicio;

    public Aventuracontroller() {
        servicio = new Aventuraservice();
    }

    public void crearAventura(Aventura aventura) {
        servicio.agregarAventura(aventura);
    }

    public List<Aventura> listarAventuras() {
        return servicio.obtenerAventuras();
    }

    public Aventura consultarAventura(int id) {
        return servicio.buscarAventura(id);
    }
    public void registrarDecision(String decision) {
        servicio.registrarDecision(decision);
    }

    public List<String> obtenerDecisiones() {
        return servicio.obtenerDecisiones();
    }
}
