
package com.universo.universocoraline.model;

public class PruebaC {

    public static void main(String[] args) {

        CrearPersonaje fabrica = new CrearPersonaje();

        Personaje humano = fabrica.crearPersonaje(
                "Humano",
                "Coraline",
                "Curiosa",
                "Valentía",
                "Impulsividad",
                "Amistad",
                "Protagonista"
        );

        Personaje animal = fabrica.crearPersonaje(
                "Animal",
                "Gato",
                "Misterioso",
                "Orientación",
                "Felino",
                "Compañía",
                "Guía"
        );

        Personaje otro = fabrica.crearPersonaje(
                "Otro",
                "Otra Madre",
                "Manipuladora",
                "Control",
                "Apariencia humana",
                "Alto",
                "Manipulador"
        );

        System.out.println("=== PRUEBA FACTORY ===");

        humano.mostrarInformacion();
        System.out.println("--------------------");

        animal.mostrarInformacion();
        System.out.println("--------------------");

        otro.mostrarInformacion();
    }
}
