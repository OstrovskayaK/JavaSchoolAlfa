package ru.alfabank.homework12;

public class InvalidPassengerNameException extends NullPointerException {
    public InvalidPassengerNameException(String message) {
        super(message);
    }
}