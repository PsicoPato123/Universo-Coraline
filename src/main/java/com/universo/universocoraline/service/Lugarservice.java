package com.universo.universocoraline.service;
import com.universo.universocoraline.model.Lugar;
import com.universo.universocoraline.repository.Lugarrepository;
import java.util.List;

/**
 *
 * @author User
 */
public class Lugarservice {
  
    private Lugarrepository repositorio;

    public Lugarservice() {
        repositorio = new Lugarrepository();
    }

    public void agregarLugar(Lugar lugar) {
        repositorio.guardar(lugar);
    }

    public List<Lugar> obtenerLugares() {
        return repositorio.listar();
    }
}

