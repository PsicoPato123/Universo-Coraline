package com.universo.universocoraline.resources;
import com.universo.universocoraline.controller.Aventuracontroller;
import com.universo.universocoraline.model.Aventura;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Consumes;
/**
 *
 * @author User
 */
@Path ("aventuras")
public class Aventuraresource {
 private Aventuracontroller controlador;

    public Aventuraresource() {
        controlador = new Aventuracontroller();

        if (controlador.listarAventuras().isEmpty()) {
            controlador.crearAventura(
                new Aventura(
                    1,
                    "El otro mundo",
                    "Media",
                    "Descubrir los secretos de la Otra Madre",
                    "Regresar al mundo real"
                )
            );
        }
    }
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String obtenerAventuras() {

        List<Aventura> aventuras = controlador.listarAventuras();
        String resultado = "[";

        for (int i = 0; i < aventuras.size(); i++) {
            Aventura aventura = aventuras.get(i);

            resultado += "{"
                    + "\"id\":" + aventura.getId() + ","
                    + "\"nombre\":\"" + aventura.getNombre() + "\","
                    + "\"dificultad\":\"" + aventura.getDificultad() + "\","
                    + "\"objetivo\":\"" + aventura.getObjetivo() + "\","
                    + "\"recompensa\":\"" + aventura.getRecompensa() + "\""
                    + "}";

            if (i < aventuras.size() - 1) {
                resultado += ",";
            }
        }

        resultado += "]";
        return resultado;
    }   
        @POST
    @Path("decisiones")
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.TEXT_PLAIN)
    public String registrarDecision(String decision) {

        controlador.registrarDecision(decision);

        return "Decisión registrada: " + decision;
    }
    @GET
    @Path("decisiones")
    @Produces(MediaType.APPLICATION_JSON)
    public String obtenerDecisiones() {
    List<String> decisiones = controlador.obtenerDecisiones();
       String resultado = "[";

       for (int i = 0; i < decisiones.size(); i++) {
           resultado += "\"" + decisiones.get(i) + "\"";

           if (i < decisiones.size() - 1) {
               resultado += ",";
           }
       }
       resultado += "]";
       return resultado;
    }
}