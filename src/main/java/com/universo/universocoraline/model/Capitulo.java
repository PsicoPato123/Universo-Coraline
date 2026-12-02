package com.universo.universocoraline.model;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class Capitulo {

    private String titulo;
    private int numero;
    private List<Evento> eventos;

    public Capitulo(String titulo, int numero) {
        this.titulo = titulo;
        this.numero = numero;
        this.eventos = new ArrayList<>();
    }

    public void mostrarContenido() {
        System.out.println("Capítulo " + numero + ": " + titulo);

        for (Evento evento : eventos) {
            evento.narrar();
        }
    }

    public void agregarEvento(Evento evento) {
        eventos.add(evento);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public List<Evento> getEventos() {
        return eventos;
    }
}