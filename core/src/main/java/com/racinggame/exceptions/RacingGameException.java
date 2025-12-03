package com.racinggame.exceptions;

/**
 * Exception parente pour toutes les exceptions du jeu de course.
 */
public class RacingGameException extends Exception {
    public RacingGameException(String message) {
        super(message);
    }

    public RacingGameException(String message, Throwable cause) {
        super(message, cause);
    }

    public RacingGameException(Throwable cause) {
        super(cause);
    }
}
