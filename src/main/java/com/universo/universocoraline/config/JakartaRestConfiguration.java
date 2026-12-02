package com.universo.universocoraline.config;

import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;

@ApplicationPath("resources")
public class JakartaRestConfiguration extends ResourceConfig {

    public JakartaRestConfiguration() {
        packages("com.universo.universocoraline.resources");
        register(com.universo.universocoraline.resources.Objetoresource.class);
    }
}
