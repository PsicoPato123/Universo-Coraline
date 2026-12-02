package com.universo.universocoraline.service;
import com.universo.universocoraline.model.Aventura;
import com.universo.universocoraline.repository.Aventurarepository;
import java.util.List;

public class Aventuraservice {

    private Aventurarepository repositorio;

    public Aventuraservice() {
        repositorio = new Aventurarepository();
    }

    public void agregarAventura(Aventura aventura) {
        repositorio.guardar(aventura);
    }

    public List<Aventura> obtenerAventuras() {
        return repositorio.listar();
    }

    public Aventura buscarAventura(int id) {
        return repositorio.buscarPorId(id);
    }
    public void registrarDecision(String decision) {
        repositorio.guardarDecision(decision);
    }

    public List<String> obtenerDecisiones() {
        return repositorio.listarDecisiones();
    }
}
