package edu.oop.guild.notification;

public class LegacyOwlScroll {
    public String dispatchScroll(String recipient, String inscription) {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient must not be null or blank");
        }
        if (inscription == null || inscription.isBlank()) {
            throw new IllegalArgumentException("Inscription must not be null or blank");
        }
        return "Owl scroll sent to " + recipient + ": " + inscription;
    }
}
