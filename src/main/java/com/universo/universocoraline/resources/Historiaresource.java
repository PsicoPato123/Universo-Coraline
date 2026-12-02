package com.universo.universocoraline.resources;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
/**
 *
 * @author User
 */
@Path("historias")
public class Historiaresource {
       @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String obtenerHistorias() {
     return "["
                + "{\"id\":1,\"titulo\":\"La pequeña puerta\",\"contenido\":\"Coraline descubre una puerta secreta que conduce a una versión aparentemente perfecta de su hogar.\"},"
                + "{\"id\":2,\"titulo\":\"El otro mundo\",\"contenido\":\"Coraline vive una aventura llena de misterios y descubre las verdaderas intenciones de la Otra Madre.\"}"
                + "]";
        }
}