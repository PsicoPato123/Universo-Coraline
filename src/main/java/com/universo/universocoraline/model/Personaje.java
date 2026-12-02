package com.universo.universocoraline.model;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author User
 */
public abstract class Personaje {
 private String nombre;
    private String personalidad;
    private String habilidad;

    private Image imagen;
    private List<Lugar> lugares;
    private List<Objeto> objetos;
    private List<Historia> historias;
    private List<Personaje> relaciones;

    public Personaje(String nombre, String personalidad,
                     String habilidad) {
        this.nombre = nombre;
        this.personalidad = personalidad;
        this.habilidad = habilidad;

        this.lugares = new ArrayList<>();
        this.objetos = new ArrayList<>();
        this.historias = new ArrayList<>();
        this.relaciones = new ArrayList<>();
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Personalidad: " + personalidad);
        System.out.println("Habilidad: " + habilidad);
    }

    public void verImagen() {
        System.out.println("Imagen del personaje: " + nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPersonalidad() {
        return personalidad;
    }

    public void setPersonalidad(String personalidad) {
        this.personalidad = personalidad;
    }

    public String getHabilidad() {
        return habilidad;
    }

    public void setHabilidad(String habilidad) {
        this.habilidad = habilidad;
    }

    public Image getImagen() {
        return imagen;
    }

    public void setImagen(Image imagen) {
        this.imagen = imagen;
    }

    public List<Lugar> getLugares() {
        return lugares;
    }

    public List<Objeto> getObjetos() {
        return objetos;
    }

    public List<Historia> getHistorias() {
        return historias;
    }
    public List<Personaje> getRelaciones() {
        return relaciones;
    }    
    public void agregarLugar(Lugar lugar) {
    lugares.add(lugar);
    }
    public void agregarObjeto(Objeto objeto) {
        objetos.add(objeto);
    }

    public void agregarHistoria(Historia historia) {
        historias.add(historia);
    }

    public void agregarRelacion(Personaje personaje) {
        relaciones.add(personaje);
}
}
