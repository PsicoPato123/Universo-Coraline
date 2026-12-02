package com.universo.universocoraline.service;
import com.universo.universocoraline.model.CrearPersonaje;
import com.universo.universocoraline.model.Personaje;
import com.universo.universocoraline.repository.Peronajerepository;
import java.util.List;
/**
 *
 * @author User
 */

public class Personajeservice {

    private Peronajerepository repositorio;
    private CrearPersonaje crear;

 public Personajeservice() {
        repositorio = new Peronajerepository();
        crear = new CrearPersonaje();
    }

    public void agregarPersonaje(Personaje personaje) {
        repositorio.guardar(personaje);
    }

    public Personaje crearPersonaje(
            String tipo,
            String nombre,
            String personalidad,
            String habilidad,
            String dato1,
            String dato2,
            String dato3) {

        Personaje personaje = crear.crearPersonaje(
                tipo, nombre, personalidad, habilidad,
                dato1, dato2, dato3);

        repositorio.guardar(personaje);

        return personaje;
    }

    public List<Personaje> obtenerPersonajes() {
        return repositorio.listar();
    }

    public Personaje buscarPersonaje(String nombre) {
        return repositorio.buscarPorNombre(nombre);
    }
}