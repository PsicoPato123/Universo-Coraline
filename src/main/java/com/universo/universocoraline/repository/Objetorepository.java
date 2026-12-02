package com.universo.universocoraline.repository;
import com.universo.universocoraline.model.Objeto;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author User
 */
public class Objetorepository {
    private List<Objeto> objetos = new ArrayList<>();

    public void guardar(Objeto objeto) {
        objetos.add(objeto);
    }

    public List<Objeto> listar() {
        return objetos;
    }
}
