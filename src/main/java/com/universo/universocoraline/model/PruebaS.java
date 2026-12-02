package com.universo.universocoraline.model;

import com.universo.universocoraline.model.Estado.Bloqueado;
import com.universo.universocoraline.model.Estado.Usado;
import com.universo.universocoraline.model.Estado.Disponible;

public class PruebaS{

    public static void main(String[] args) {

        Objeto llave = new Objeto(
        "La llave de botones",
        "Una llave especial con botones en lugar de dientes.",
        "Permite abrir la puerta hacia el Otro Mundo",
        "Llave",
        "Conecta dos realidades."
        );

        System.out.println("=== PRUEBA DEL PATRÓN STATE ===");

        llave.setEstado(new Disponible());
        System.out.println("\nEstado: Disponible");
        llave.interactuar();

        llave.setEstado(new Usado());
        System.out.println("\nEstado: Utilizado");
        llave.interactuar();

        llave.setEstado(new Bloqueado());
        System.out.println("\nEstado: Bloqueado");
        llave.interactuar();
    }
}