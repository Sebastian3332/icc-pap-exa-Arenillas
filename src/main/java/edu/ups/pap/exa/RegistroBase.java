package edu.ups.pap.exa;

public final class RegistroBase implements Registro {
    @Override
    public boolean registrar(Solicitud solicitud) {
        if (solicitud == null || solicitud.codigo() == null || solicitud.codigo().isBlank()) {
            return false;
        }
        return true;

    }
}
