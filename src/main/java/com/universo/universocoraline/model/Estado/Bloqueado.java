package com.universo.universocoraline.model.Estado;

/**
 *
 * @author User
 */
public class Bloqueado implements EstadoObjeto {
    @Override
    public String interactuar() {
        return "El objeto está bloqueado y no puede utilizarse.";
    }
}
