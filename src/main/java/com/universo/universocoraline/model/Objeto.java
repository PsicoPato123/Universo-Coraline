package com.universo.universocoraline.model;
import com.universo.universocoraline.model.Estado.EstadoObjeto;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class Objeto {
      private String nombre;
    private String descripcion;
    private String poder;
    private String tipo;
    private String efecto;
    private List<Personaje> personajes;
    private EstadoObjeto estado;
    
    public Objeto(String nombre, String descripcion, String poder,
                  String tipo, String efecto) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.poder = poder;
        this.tipo = tipo;
        this.efecto = efecto;
        this.personajes = new ArrayList<>();
    }

    public void mostrarDetalle() {
        System.out.println("Objeto: " + nombre);
        System.out.println("Descripción: " + descripcion);
        System.out.println("Poder: " + poder);
        System.out.println("Tipo: " + tipo);
        System.out.println("Efecto: " + efecto);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPoder() {
        return poder;
    }

    public void setPoder(String poder) {
        this.poder = poder;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEfecto() {
        return efecto;
    }

    public void setEfecto(String efecto) {
        this.efecto = efecto;
    }
    public void agregarPersonaje(Personaje personaje) {
    personajes.add(personaje);
    }
    public List<Personaje> getPersonajes() {
    return personajes;
    }
    public void setEstado(EstadoObjeto estado) {
        this.estado = estado;
    }

    public void interactuar() {
        if (estado != null) {
            System.out.println(estado.interactuar());
        } else {
            System.out.println("El objeto no tiene un estado asignado.");
        }
    }
}
