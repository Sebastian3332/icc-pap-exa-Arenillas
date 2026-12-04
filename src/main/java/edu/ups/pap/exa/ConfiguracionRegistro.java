package edu.ups.pap.exa;

import java.util.Set;

public final class ConfiguracionRegistro {
    private ConfiguracionRegistro() {
    }

    public static ConfiguracionRegistro obtenerInstancia() {
        return obtenerInstancia();
    }

    public Set<String> dominiosPermitidos() {

        return Set.of("ups.edu.ec", "est.ups.edu.ec");
    }
}
