package com.universo.universocoraline.repository;
import com.universo.universocoraline.model.Historia;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author User
 */
public class Historiarepository {
    private List<Historia> historias = new ArrayList<>();

    public void guardar(Historia historia) {
        historias.add(historia);
    }

    public List<Historia> listar() {
        return historias;
    }

    public Historia buscarPorId(int id) {
        for (Historia historia : historias) {
            if (historia.getId() == id) {
                return historia;
            }
        }
        return null;
    }
}
