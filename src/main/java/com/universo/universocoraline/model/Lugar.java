package com.universo.universocoraline.model;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author User
 */
public class Lugar {
    
    private String nombre;
    private String descripcion;
    private Image imagen;
    private String caracteristicas;
    private String tipo;

    private List<Objeto> objetos;

    public Lugar(String nombre, String descripcion, Image imagen,
                 String caracteristicas, String tipo) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagen = imagen;
        this.caracteristicas = caracteristicas;
        this.tipo = tipo;

        this.objetos = new ArrayList<>();
    }

    public void mostrarDetalles() {
        System.out.println("Lugar: " + nombre);
        System.out.println("Descripción: " + descripcion);
        System.out.println("Características: " + caracteristicas);
        System.out.println("Tipo: " + tipo);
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

    public Image getImagen() {
        return imagen;
    }

    public void setImagen(Image imagen) {
        this.imagen = imagen;
    }

    public String getCaracteristicas() {
        return caracteristicas;
    }

    public void setCaracteristicas(String caracteristicas) {
        this.caracteristicas = caracteristicas;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<Objeto> getObjetos() {
        return objetos;
    }
    public void agregarObjeto(Objeto objeto) {
    objetos.add(objeto);
    }
}
