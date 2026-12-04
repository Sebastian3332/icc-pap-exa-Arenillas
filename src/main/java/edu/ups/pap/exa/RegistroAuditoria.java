package edu.ups.pap.exa;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class RegistroAuditoria implements Registro {
    private final Registro siguiente;
    private final List<Intento> intentos = new ArrayList<>();

    public RegistroAuditoria(Registro siguiente) {
        this.siguiente = Objects.requireNonNull(siguiente);
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        boolean aceptado = siguiente.registrar(solicitud);
        String codigo = (solicitud != null) ? solicitud.codigo() : null;
        intentos.add(new Intento(codigo, aceptado));
        return aceptado;
    }

    public List<Intento> historial() {

        return List.copyOf(intentos);
    }
}
