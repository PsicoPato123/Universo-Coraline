package com.universo.universocoraline.repository;
import com.universo.universocoraline.model.Aventura;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class Aventurarepository {
    private List<Aventura> aventuras = new ArrayList<>();

    private static List<String> decisiones = new ArrayList<>();

    public void guardar(Aventura aventura) {
        aventuras.add(aventura);
    }

    public List<Aventura> listar() {
        return aventuras;
    }

    public Aventura buscarPorId(int id) {
        for (Aventura aventura : aventuras) {
            if (aventura.getId() == id) {
                return aventura;
            }
        }

        return null;
    }

    public void guardarDecision(String decision) {
        decisiones.add(decision);
    }

    public List<String> listarDecisiones() {
        return decisiones;
    }
}
