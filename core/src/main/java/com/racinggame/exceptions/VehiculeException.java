package com.racinggame.exceptions;

/**
 * Exception levée quand une erreur concerne un véhicule.
 */
public class VehiculeException extends RacingGameException {
    public VehiculeException(String message) {
        super(message);
    }

    public VehiculeException(String message, Throwable cause) {
        super(message, cause);
    }

    public VehiculeException(Throwable cause) {
        super(cause);
    }
}
