package com.universo.universocoraline.service;
import com.universo.universocoraline.model.Objeto;
import com.universo.universocoraline.repository.Objetorepository;
import java.util.List;

/**
 *
 * @author User
 */
public class Objetoservice { 
    private Objetorepository repositorio;

    public Objetoservice() {
        repositorio = new Objetorepository();
    }

    public void agregarObjeto(Objeto objeto) {
        repositorio.guardar(objeto);
    }

    public List<Objeto> obtenerObjetos() {
        return repositorio.listar();
    }
}
