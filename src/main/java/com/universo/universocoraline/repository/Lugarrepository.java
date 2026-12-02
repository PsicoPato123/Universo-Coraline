package com.universo.universocoraline.repository;
import com.universo.universocoraline.model.Lugar;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author User
 */
public class Lugarrepository {
        private List<Lugar> lugares = new ArrayList<>();

    public void guardar(Lugar lugar) {
        lugares.add(lugar);
    }

    public List<Lugar> listar() {
        return lugares;
    }
}
