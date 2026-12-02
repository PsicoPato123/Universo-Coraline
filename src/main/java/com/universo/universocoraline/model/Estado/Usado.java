package com.universo.universocoraline.model.Estado;

/**
 *
 * @author User
 */
public class Usado implements EstadoObjeto {
    @Override
    public String interactuar() {
        return "El objeto ya fue utilizado y no puede volver a usarse.";
    }
}
