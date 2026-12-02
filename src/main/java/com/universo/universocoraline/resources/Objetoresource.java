package com.universo.universocoraline.resources;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
/**
/**
 *
 * @author User
 */
@Path("objetos")
public class Objetoresource {
        @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String obtenerObjetos() {
        return "["
                + "{\"nombre\":\"La llave de botones\",\"tipo\":\"Llave\",\"poder\":\"Permite abrir la puerta hacia el Otro Mundo\",\"efecto\":\"Conecta dos realidades.\"},"
                + "{\"nombre\":\"La piedra perforada\",\"tipo\":\"Piedra\",\"poder\":\"Permite descubrir aquello que permanece oculto\",\"efecto\":\"Revela secretos y presencias misteriosas.\"}"
                + "]";
    }
}