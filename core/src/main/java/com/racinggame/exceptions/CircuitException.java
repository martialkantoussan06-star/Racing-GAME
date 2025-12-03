package com.racinggame.exceptions;

/**
 * Exception levée quand une erreur concerne un circuit.
 */
public class CircuitException extends RacingGameException {
    public CircuitException(String message) {
        super(message);
    }

    public CircuitException(String message, Throwable cause) {
        super(message, cause);
    }

    public CircuitException(Throwable cause) {
        super(cause);
    }
}
