package com.parkingmanagementmodern;

import com.parkingmanagementmodern.view.LoginFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 * Classe principale de l'application ParkingManagementModern
 * Application de gestion de parking avec interface moderne
 * 
 * Cette classe lance l'application et affiche d'abord la fenêtre de login (LoginFrame)
 * puis ouvre MainFrame après une connexion réussie
 */
public class Main {
    /**
     * Point d'entrée principal de l'application
     * @param args Arguments de la ligne de commande
     */
    public static void main(String[] args) {
        // Configuration du Look and Feel moderne
        configureLookAndFeel();

        // Lancer l'application dans l'Event Dispatch Thread
        // Swing nécessite que toutes les opérations sur les composants GUI
        // soient effectuées dans l'Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Créer et afficher la fenêtre de login
                // LoginFrame vérifie les identifiants et ouvre MainFrame si la connexion réussit
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
                
                System.out.println("Application Parking Management Modern démarrée avec succès !");
            } catch (Exception e) {
                System.err.println("Erreur lors du démarrage de l'application: " + e.getMessage());
                e.printStackTrace();
                // Afficher un message d'erreur à l'utilisateur
                javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Erreur lors du démarrage de l'application:\n" + e.getMessage(),
                    "Erreur",
                    javax.swing.JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }

    /**
     * Configure le Look and Feel de l'application pour un rendu moderne
     */
    private static void configureLookAndFeel() {
        try {
            // Utiliser le Look and Feel système pour un rendu moderne et natif
            // Cela donne un meilleur rendu sur chaque système d'exploitation
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Configuration supplémentaire pour améliorer l'apparence
            UIManager.put("swing.boldMetal", Boolean.FALSE);
            
        } catch (ClassNotFoundException e) {
            System.err.println("Classe Look and Feel introuvable: " + e.getMessage());
        } catch (InstantiationException e) {
            System.err.println("Erreur d'instanciation du Look and Feel: " + e.getMessage());
        } catch (IllegalAccessException e) {
            System.err.println("Accès illégal au Look and Feel: " + e.getMessage());
        } catch (UnsupportedLookAndFeelException e) {
            System.err.println("Look and Feel non supporté: " + e.getMessage());
            // En cas d'erreur, continuer avec le Look and Feel par défaut
        }
    }
}

