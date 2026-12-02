package com.universo.universocoraline.model;

/**
 *
 * @author User
 */
public class CrearPersonaje {
 public Personaje crearPersonaje(
            String tipo,
            String nombre,
            String personalidad,
            String habilidad,
            String dato1,
            String dato2,
            String dato3) {

        switch (tipo.toLowerCase()) {

            case "humano":
                return new Humano(
                        nombre, personalidad, habilidad,
                        dato1, dato2, dato3);

            case "animal":
                return new Animal(
                        nombre, personalidad, habilidad,
                        dato1, dato2, dato3);

            case "otro":
                return new Otro(
                        nombre, personalidad, habilidad,
                        dato1, dato2, dato3);

            default:
                throw new IllegalArgumentException(
                        "Tipo de personaje no válido: " + tipo);
        }
    }
}
