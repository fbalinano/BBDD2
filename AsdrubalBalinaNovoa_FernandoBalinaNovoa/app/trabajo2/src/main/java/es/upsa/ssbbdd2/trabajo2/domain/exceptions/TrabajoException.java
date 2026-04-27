package es.upsa.ssbbdd2.trabajo2.domain.exceptions;

public class TrabajoException extends Exception {
    public TrabajoException() {

    }

    public TrabajoException(String message) {

        super(message);

    }

    public TrabajoException(String message, Throwable cause) {

        super(message, cause);

    }
}
