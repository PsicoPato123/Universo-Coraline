package com.universo.universocoraline.model;
import com.universo.universocoraline.model.estrategia.Estrategiaaventura;

/**
 *
 * @author User
 */
public class Aventura {
    private int id;
    private String nombre;
    private String dificultad;
    private String objetivo;
    private String recompensa;
    private Estrategiaaventura estrategia; 
    
    public Aventura(int id, String nombre, String dificultad,
                    String objetivo, String recompensa) {
        this.id = id;
        this.nombre = nombre;
        this.dificultad = dificultad;
        this.objetivo = objetivo;
        this.recompensa = recompensa;
    }

    public void mostrarAventura() {
        System.out.println("Aventura: " + nombre);
        System.out.println("Dificultad: " + dificultad);
        System.out.println("Objetivo: " + objetivo);
        System.out.println("Recompensa: " + recompensa);
    }
    
    public void setEstrategia(Estrategiaaventura estrategia) {
    this.estrategia = estrategia;
    }

    public void ejecutarEstrategia() {
        if (estrategia != null) {
            System.out.println(estrategia.ejecutar());
        } else {
            System.out.println("Esta aventura aún no tiene una estrategia.");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDificultad() {
        return dificultad;
    }

    public void setDificultad(String dificultad) {
        this.dificultad = dificultad;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public String getRecompensa() {
        return recompensa;
    }

    public void setRecompensa(String recompensa) {
        this.recompensa = recompensa;
    }
}
