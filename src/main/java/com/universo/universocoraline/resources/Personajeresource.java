package com.universo.universocoraline.resources;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
/**
 *
 * @author User
 */
@Path("personajes")
public class Personajeresource {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String obtenerPersonajes() {
        return "["
                + "{\"nombre\":\"Coraline Jones\",\"tipo\":\"Humano\",\"personalidad\":\"Curiosa y valiente\",\"habilidad\":\"Gran capacidad de observación\"},"
                + "{\"nombre\":\"La Otra Madre\",\"tipo\":\"Otro\",\"personalidad\":\"Manipuladora y misteriosa\",\"habilidad\":\"Crear ilusiones\"}"
                + "]";
    }
}
