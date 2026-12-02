package com.universo.universocoraline.model;

import com.universo.universocoraline.model.estrategia.Ingenio;
import com.universo.universocoraline.model.estrategia.Valentia;
import com.universo.universocoraline.model.estrategia.Sigilo;

public class PruebaE {

    public static void main(String[] args) {

        Aventura aventura = new Aventura(
                1,
                "Escapar de la Otra Madre",
                "Alta",
                "Encontrar la salida del Otro Mundo",
                "Regresar al mundo real"
        );

        System.out.println("=== PRUEBA DEL PATRÓN STRATEGY ===");

        aventura.setEstrategia(new Sigilo());
        System.out.println("\nEstrategia: Sigilo");
        aventura.ejecutarEstrategia();

        aventura.setEstrategia(new Ingenio());
        System.out.println("\nEstrategia: Ingenio");
        aventura.ejecutarEstrategia();

        aventura.setEstrategia(new Valentia());
        System.out.println("\nEstrategia: Valentía");
        aventura.ejecutarEstrategia();
    }
}