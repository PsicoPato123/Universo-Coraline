package com.universo.universocoraline.controller;
import com.universo.universocoraline.model.Personaje;
import com.universo.universocoraline.service.Personajeservice;
import java.util.List;
/**
 *
 * @author User
 */

public class Personajecontroller {

    private Personajeservice servicio;
    private Personaje personaje;

    public Personajecontroller() {
        servicio = new Personajeservice();
    }

    public Personajecontroller(Personaje personaje) {
        this();
        this.personaje = personaje;
        servicio.agregarPersonaje(personaje);
    }

    public void agregarPersonaje(Personaje personaje) {
        servicio.agregarPersonaje(personaje);
    }

    public Personaje crearPersonaje(
            String tipo,
            String nombre,
            String personalidad,
            String habilidad,
            String dato1,
            String dato2,
            String dato3) {

        personaje = servicio.crearPersonaje(
                tipo, nombre, personalidad, habilidad,
                dato1, dato2, dato3);

        return personaje;
    }

    public List<Personaje> obtenerPersonajes() {
        return servicio.obtenerPersonajes();
    }

    public Personaje buscarPersonaje(String nombre) {
        return servicio.buscarPersonaje(nombre);
    }

    public void consultarPersonaje() {
        if (personaje != null) {
            personaje.mostrarInformacion();
        }
    }
}