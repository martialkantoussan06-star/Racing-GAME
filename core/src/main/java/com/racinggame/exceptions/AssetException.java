package com.racinggame.exceptions;

/**
 * Exception levée quand une erreur concerne le chargement ou la gestion des assets.
 */
public class AssetException extends RacingGameException {
    public AssetException(String message) {
        super(message);
    }

    public AssetException(String message, Throwable cause) {
        super(message, cause);
    }

    public AssetException(Throwable cause) {
        super(cause);
    }
}
