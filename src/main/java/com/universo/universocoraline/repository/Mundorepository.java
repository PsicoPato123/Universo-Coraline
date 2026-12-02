package com.universo.universocoraline.repository;
import com.universo.universocoraline.model.Mundo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class Mundorepository {
private List<Mundo> mundos = new ArrayList<>();

    public void guardar(Mundo mundo) {
        mundos.add(mundo);
    }

    public List<Mundo> listar() {
        return mundos;
    }

    public Mundo buscarPorId(int id) {
        for (Mundo mundo : mundos) {
            if (mundo.getId() == id) {
                return mundo;
            }
        }
        return null;
    }    
}
