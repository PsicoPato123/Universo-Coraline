package com.universo.universocoraline.resources;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
/**
 *
 * @author User
 */
@Path("mundos")
public class Mundoresource {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String obtenerMundos() {
        return "["
                + "{\"id\":1,\"nombre\":\"Mundo Real\",\"descripcion\":\"El lugar donde comienza la aventura de Coraline.\"},"
                + "{\"id\":2,\"nombre\":\"Otro Mundo\",\"descripcion\":\"Una realidad misteriosa llena de secretos.\"}"
                + "]";
    }
}
