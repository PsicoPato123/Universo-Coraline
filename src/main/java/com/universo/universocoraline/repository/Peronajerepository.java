package com.universo.universocoraline.repository;
import com.universo.universocoraline.model.Personaje;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author User
 */
public class Peronajerepository {
    private List<Personaje> personajes = new ArrayList<>();

    public void guardar(Personaje personaje) {
        personajes.add(personaje);
    }

    public List<Personaje> listar() {
        return personajes;
    }

    public Personaje buscarPorNombre(String nombre) {
        for (Personaje personaje : personajes) {
            if (personaje.getNombre().equalsIgnoreCase(nombre)) {
                return personaje;
            }
        }
        return null;
    }
}
