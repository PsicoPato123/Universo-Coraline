package com.universo.universocoraline.model;

/**
 *
 * @author User
 */
public class Otro extends Personaje {

    private String apariencia;
    private String nivelPeligro;
    private String comportamiento;

    public Otro(String nombre, String personalidad, String habilidad,
                String apariencia, String nivelPeligro,
                String comportamiento) {

        super(nombre, personalidad, habilidad);

        this.apariencia = apariencia;
        this.nivelPeligro = nivelPeligro;
        this.comportamiento = comportamiento;
    }

    public String getApariencia() {
        return apariencia;
    }

    public void setApariencia(String apariencia) {
        this.apariencia = apariencia;
    }

    public String getNivelPeligro() {
        return nivelPeligro;
    }

    public void setNivelPeligro(String nivelPeligro) {
        this.nivelPeligro = nivelPeligro;
    }

    public String getComportamiento() {
        return comportamiento;
    }

    public void setComportamiento(String comportamiento) {
        this.comportamiento = comportamiento;
    }
}