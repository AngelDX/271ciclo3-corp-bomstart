package com.upeu.bomstart.services;

/**
 * Se lanza cuando una operación viola una regla de negocio (por ejemplo, un código repetido).
 * El controlador la captura y muestra el mensaje al usuario sin perder lo que escribió.
 */
public class ReglaNegocioException extends RuntimeException {

    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
