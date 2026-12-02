
package com.universo.universocoraline.model;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author User
 */
public class Historia {
    private int id;
    private String titulo;
    private String contenido;

    private Personaje personaje;
    private Mundo mundo;
    
    private List<Capitulo> capitulos;
    private List<Aventura> aventuras;

    public Historia(int id, String titulo, String contenido,
                    Personaje personaje, Mundo mundo) {
        this.id = id;
        this.titulo = titulo;
        this.contenido = contenido;
        this.personaje = personaje;
        this.mundo = mundo;
        this.capitulos = new ArrayList<>();
        this.aventuras = new ArrayList<>();
    }

    public void mostrarHistoria() {
        System.out.println("Título: " + titulo);
        System.out.println(contenido);
    }

    // Getters y setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public Personaje getPersonaje() {
        return personaje;
    }

    public void setPersonaje(Personaje personaje) {
        this.personaje = personaje;
    }

    public Mundo getMundo() {
        return mundo;
    }

    public void setMundo(Mundo mundo) {
        this.mundo = mundo;
    }
    public void agregarCapitulo(Capitulo capitulo) {
    capitulos.add(capitulo);
}

    public void agregarAventura(Aventura aventura) {
        aventuras.add(aventura);
    }

    public List<Capitulo> getCapitulos() {
        return capitulos;
    }

    public List<Aventura> getAventuras() {
        return aventuras;
    }
}
