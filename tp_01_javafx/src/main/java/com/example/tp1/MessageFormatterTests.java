package com.example.tp1;

public class MessageFormatterTests {

    public static void main(String[] args) {
        // Test cas nominal : prenom simple
        String m1 = MessageFormatter.buildWelcomeMessage("Lydia");
        assert m1.equals("Bonjour Lydia, bienvenue dans JavaFX.") : "Echec cas nominal";

        // Test espaces parasites : le trim doit etre applique
        String m2 = MessageFormatter.buildWelcomeMessage("  Adam  ");
        assert m2.equals("Bonjour Adam, bienvenue dans JavaFX.") : "Echec cas espaces";

        // Test saisie vide (espaces uniquement)
        String m3 = MessageFormatter.buildWelcomeMessage("   ");
        assert m3.equals("Veuillez saisir un prenom.") : "Echec cas vide";

        // Test null : doit lever IllegalArgumentException
        boolean thrown = false;
        try {
            MessageFormatter.buildWelcomeMessage(null);
        } catch (IllegalArgumentException e) {
            thrown = true; // exception attendue
        }
        assert thrown : "Echec cas null : exception attendue";

        System.out.println("Tous les tests MessageFormatter passent.");
    }
}
