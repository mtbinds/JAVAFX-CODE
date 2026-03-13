package com.example.tp1;

public final class MessageFormatter {

    private MessageFormatter() {
    }

    public static String buildWelcomeMessage(String name) {
        // Precondition stricte : null est une erreur de programmation, pas d'usage
        if (name == null) {
            throw new IllegalArgumentException("name ne peut pas etre null");
        }

        // Normalise : supprime les espaces parasites en debut/fin
        String normalized = name.trim();

        // Cas d'usage : l'utilisateur a saisi uniquement des espaces
        if (normalized.isEmpty()) {
            return "Veuillez saisir un prenom.";
        }

        // Cas nominal : message de bienvenue personnalise
        return "Bonjour " + normalized + ", bienvenue dans JavaFX.";
    }
}
