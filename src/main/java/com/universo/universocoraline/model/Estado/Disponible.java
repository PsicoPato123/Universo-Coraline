package com.universo.universocoraline.model.Estado;

/**
 *
 * @author User
 */
public class Disponible implements EstadoObjeto {
    @Override
    public String interactuar() {
        return "El objeto está disponible y puede utilizarse.";
    }
}
