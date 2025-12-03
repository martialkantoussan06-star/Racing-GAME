package com.racinggame.exceptions;

/**
 * Exception levée quand une erreur concerne un écran (Screen).
 */
public class ScreenException extends RacingGameException {
    public ScreenException(String message) {
        super(message);
    }

    public ScreenException(String message, Throwable cause) {
        super(message, cause);
    }

    public ScreenException(Throwable cause) {
        super(cause);
    }
}
