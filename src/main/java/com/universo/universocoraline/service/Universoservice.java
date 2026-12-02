package com.universo.universocoraline.service;
import com.universo.universocoraline.model.Mundo;
import com.universo.universocoraline.repository.Mundorepository;
import java.util.List;
/**
 *
 * @author User
 */

public class Universoservice {
 private Mundorepository repositorio;

    public Universoservice() {
        repositorio = new Mundorepository();
    }

    public void agregarMundo(Mundo mundo) {
        repositorio.guardar(mundo);
    }

    public List<Mundo> obtenerMundos() {
        return repositorio.listar();
    }

    public Mundo buscarMundo(int id) {
        return repositorio.buscarPorId(id);
    }
}