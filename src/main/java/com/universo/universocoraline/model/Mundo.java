package com.universo.universocoraline.model;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author User
 */
public class Mundo {
     private String nombre;
    private int id;
    private String descripcion;

    private List<Lugar> lugares;
    private List<Personaje> personajes;
    private List<Objeto> objetos;
    private List<Historia> historias;

    public Mundo(String nombre, int id, String descripcion) {
        this.nombre = nombre;
        this.id = id;
        this.descripcion = descripcion;

        this.lugares = new ArrayList<>();
        this.personajes = new ArrayList<>();
        this.objetos = new ArrayList<>();
        this.historias = new ArrayList<>();
    }

    public void explorar() {
        System.out.println("Explorando el mundo: " + nombre);
        System.out.println(descripcion);
    }

    public void imagen() {
        System.out.println("Imagen del mundo: " + nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Lugar> getLugares() {
        return lugares;
    }

    public List<Personaje> getPersonajes() {
        return personajes;
    }

    public List<Objeto> getObjetos() {
        return objetos;
    }

    public List<Historia> getHistorias() {
        return historias;
    }
    public void agregarLugar(Lugar lugar) {
    lugares.add(lugar);
}
    public void agregarPersonaje(Personaje personaje) {
        personajes.add(personaje);
    }

    public void agregarObjeto(Objeto objeto) {
        objetos.add(objeto);
    }

    public void agregarHistoria(Historia historia) {
        historias.add(historia);
    }
}
