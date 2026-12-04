package fr.iamdamba.javabookshelfapi.models.exception;

public class NotFoundRessourceException extends Exception {
    public NotFoundRessourceException(String message) {
        super(message);
    }
}
