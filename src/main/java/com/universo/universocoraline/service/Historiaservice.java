package com.universo.universocoraline.service;
import com.universo.universocoraline.model.Historia;
import com.universo.universocoraline.repository.Historiarepository;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class Historiaservice {
private Historiarepository repositorio;

    public Historiaservice() {
        repositorio = new Historiarepository();
    }

    public void agregarHistoria(Historia historia) {
        repositorio.guardar(historia);
    }

    public List<Historia> obtenerHistorias() {
        return repositorio.listar();
    }

    public Historia buscarHistoria(int id) {
        return repositorio.buscarPorId(id);
    }
}
