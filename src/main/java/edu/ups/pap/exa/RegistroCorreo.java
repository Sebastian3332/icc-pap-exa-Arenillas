package edu.ups.pap.exa;

public final class RegistroCorreo implements Registro {

    private final Registro siguiente;

    public RegistroCorreo(Registro siguiente) {
        this.siguiente = siguiente;
    }

    /**
     * (non-Javadoc)
     * Validar que la solicitud y el correo de esta no sean nulos
     * Validar que cumpla con la expresion regular
     * Validar que se registre siguiente.registrar(solicitud)
     * 
     * @see edu.ups.pap.exa.Registro#registrar(edu.ups.pap.exa.Solicitud)
     */
    @Override
    public boolean registrar(Solicitud solicitud) {
        if (solicitud == null) {
            return false;
        }
        return siguiente.registrar(solicitud);
    }

    private boolean esCorreoValido(String correo) {
        if (correo == null || correo.isEmpty()) {
            return false;
        }
        int arrobaIndex = correo.indexOf('@');
        if (arrobaIndex <= 0 || arrobaIndex != correo.lastIndexOf('@')) {
            return false;
        }
        String parteLocal = correo.substring(arrobaIndex);

        return true;
    }
}
