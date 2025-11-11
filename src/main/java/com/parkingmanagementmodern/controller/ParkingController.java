package com.parkingmanagementmodern.controller;

import com.parkingmanagementmodern.model.Voiture;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDateTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Contrôleur pour la gestion du parking
 * Gère une liste de voitures et synchronise automatiquement avec un JTable
 */
public class ParkingController {
    private List<Voiture> voitures;
    private DefaultTableModel tableModel;
    
    // Chemin du fichier de sauvegarde
    private static final String DATA_DIR = "data";
    private static final String DATA_FILE = "parking_data.json";
    private static final Path DATA_PATH = Paths.get(DATA_DIR, DATA_FILE);
    private static final DateTimeFormatter DATE_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Constructeur par défaut
     * Charge automatiquement les données sauvegardées
     */
    public ParkingController() {
        this.voitures = new ArrayList<>();
        initializeTableModel();
        // Charger les données au démarrage
        chargerDonnees();
    }

    /**
     * Initialise le modèle de tableau pour le JTable
     */
    private void initializeTableModel() {
        // Créer un DefaultTableModel avec les colonnes de la classe Voiture
        this.tableModel = new DefaultTableModel(Voiture.getColumnNames(), 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Rendre les cellules non éditables directement dans le tableau
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return String.class;
            }
        };
        
        // Charger les voitures existantes dans le modèle
        refreshTableModel();
    }

    /**
     * Ajoute une voiture à la liste et met à jour le tableau
     * @param voiture La voiture à ajouter
     * @return true si l'ajout a réussi, false si une voiture avec la même plaque existe déjà
     */
    public boolean ajouterVoiture(Voiture voiture) {
        if (voiture == null) {
            return false;
        }

        // Vérifier si une voiture avec la même plaque existe déjà
        if (voiture.getPlaque() != null && 
            voitures.stream().anyMatch(v -> voiture.getPlaque().equals(v.getPlaque()))) {
            return false;
        }

        // Si l'heure d'entrée n'est pas définie, la définir à maintenant
        if (voiture.getHeureEntree() == null) {
            voiture.setHeureEntree(LocalDateTime.now());
        }

        voitures.add(voiture);
        refreshTableModel();
        sauvegarderDonnees(); // Sauvegarder après ajout
        return true;
    }

    /**
     * Ajoute une voiture avec les paramètres spécifiés
     * @param plaque La plaque d'immatriculation
     * @param marque La marque de la voiture
     * @param modele Le modèle de la voiture
     * @return true si l'ajout a réussi, false sinon
     */
    public boolean ajouterVoiture(String plaque, String marque, String modele) {
        Voiture voiture = new Voiture(plaque, marque, modele);
        return ajouterVoiture(voiture);
    }

    /**
     * Supprime une voiture par son numéro de plaque
     * @param plaque Le numéro de plaque de la voiture à supprimer
     * @return true si la suppression a réussi, false si la voiture n'a pas été trouvée
     */
    public boolean supprimerVoiture(String plaque) {
        if (plaque == null || plaque.trim().isEmpty()) {
            return false;
        }

        boolean removed = voitures.removeIf(v -> 
            v.getPlaque() != null && v.getPlaque().equalsIgnoreCase(plaque.trim())
        );

        if (removed) {
            refreshTableModel();
            sauvegarderDonnees(); // Sauvegarder après suppression
        }

        return removed;
    }

    /**
     * Supprime une voiture par son index dans la liste
     * @param index L'index de la voiture à supprimer
     * @return true si la suppression a réussi, false si l'index est invalide
     */
    public boolean supprimerVoiture(int index) {
        if (index >= 0 && index < voitures.size()) {
            voitures.remove(index);
            refreshTableModel();
            sauvegarderDonnees(); // Sauvegarder après suppression
            return true;
        }
        return false;
    }

    /**
     * Retourne toutes les voitures
     * @return Une copie de la liste des voitures
     */
    public List<Voiture> getToutesLesVoitures() {
        return new ArrayList<>(voitures);
    }

    /**
     * Retourne une voiture par sa plaque
     * @param plaque Le numéro de plaque
     * @return La voiture trouvée ou null
     */
    public Voiture getVoitureParPlaque(String plaque) {
        if (plaque == null || plaque.trim().isEmpty()) {
            return null;
        }

        return voitures.stream()
                .filter(v -> v.getPlaque() != null && 
                           v.getPlaque().equalsIgnoreCase(plaque.trim()))
                .findFirst()
                .orElse(null);
    }

    /**
     * Retourne le nombre de voitures dans le parking
     * @return Le nombre de voitures
     */
    public int getNombreVoitures() {
        return voitures.size();
    }

    /**
     * Vide la liste des voitures et met à jour le tableau
     */
    public void viderListe() {
        voitures.clear();
        refreshTableModel();
        sauvegarderDonnees(); // Sauvegarder après vidage
    }

    /**
     * Rafraîchit le modèle de tableau avec les données actuelles
     * Cette méthode est appelée automatiquement après chaque modification
     */
    public void refreshTableModel() {
        if (tableModel == null) {
            return;
        }

        // Vider le modèle
        tableModel.setRowCount(0);

        // Ajouter toutes les voitures
        for (Voiture voiture : voitures) {
            tableModel.addRow(voiture.toTableRow());
        }

        // Notifier les listeners du changement
        tableModel.fireTableDataChanged();
    }

    /**
     * Retourne le modèle de tableau pour l'utiliser avec un JTable
     * @return Le DefaultTableModel synchronisé avec la liste des voitures
     */
    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    /**
     * Met à jour une voiture existante
     * @param anciennePlaque La plaque de la voiture à mettre à jour
     * @param nouvelleVoiture La nouvelle voiture avec les données mises à jour
     * @return true si la mise à jour a réussi, false sinon
     */
    public boolean mettreAJourVoiture(String anciennePlaque, Voiture nouvelleVoiture) {
        if (anciennePlaque == null || nouvelleVoiture == null) {
            return false;
        }

        Voiture voitureExistante = getVoitureParPlaque(anciennePlaque);
        if (voitureExistante == null) {
            return false;
        }

        // Mettre à jour les attributs
        voitureExistante.setPlaque(nouvelleVoiture.getPlaque());
        voitureExistante.setMarque(nouvelleVoiture.getMarque());
        voitureExistante.setModele(nouvelleVoiture.getModele());
        voitureExistante.setHeureEntree(nouvelleVoiture.getHeureEntree());

        refreshTableModel();
        sauvegarderDonnees(); // Sauvegarder après mise à jour
        return true;
    }

    /**
     * Vérifie si une voiture avec la plaque donnée existe
     * @param plaque Le numéro de plaque
     * @return true si la voiture existe, false sinon
     */
    public boolean voitureExiste(String plaque) {
        return getVoitureParPlaque(plaque) != null;
    }

    // Constantes pour le calcul du tarif
    private static final double TARIF_PAR_HEURE = 5.0; // 5 unités par heure

    /**
     * Calcule le tarif d'une voiture selon la durée de stationnement
     * Tarif : 5 unités par heure (arrondi à l'heure supérieure)
     * @param plaque Le numéro de plaque de la voiture
     * @return Le montant total à payer, ou -1 si la voiture n'existe pas
     */
    public double calculerTarif(String plaque) {
        Voiture voiture = getVoitureParPlaque(plaque);
        if (voiture == null || voiture.getHeureEntree() == null) {
            return -1;
        }

        return calculerTarif(voiture);
    }

    /**
     * Calcule le tarif d'une voiture selon la durée de stationnement
     * Tarif : 5 unités par heure (arrondi à l'heure supérieure)
     * @param voiture La voiture pour laquelle calculer le tarif
     * @return Le montant total à payer, ou -1 si l'heure d'entrée est invalide
     */
    public double calculerTarif(Voiture voiture) {
        if (voiture == null || voiture.getHeureEntree() == null) {
            return -1;
        }

        LocalDateTime heureEntree = voiture.getHeureEntree();
        LocalDateTime maintenant = LocalDateTime.now();

        // Calculer la durée de stationnement
        Duration duree = Duration.between(heureEntree, maintenant);

        // Si la durée est négative (erreur de date), retourner -1
        if (duree.isNegative()) {
            return -1;
        }

        // Calculer le nombre d'heures (arrondi à l'heure supérieure)
        long minutes = duree.toMinutes();
        double heures = Math.ceil(minutes / 60.0); // Arrondi à l'heure supérieure

        // Minimum 1 heure même si moins d'une heure
        if (heures < 1.0) {
            heures = 1.0;
        }

        // Calculer le tarif
        return heures * TARIF_PAR_HEURE;
    }

    /**
     * Calcule la durée de stationnement en heures et minutes
     * @param voiture La voiture
     * @return Un tableau [heures, minutes], ou null si la voiture est invalide
     */
    public long[] calculerDureeStationnement(Voiture voiture) {
        if (voiture == null || voiture.getHeureEntree() == null) {
            return null;
        }

        LocalDateTime heureEntree = voiture.getHeureEntree();
        LocalDateTime maintenant = LocalDateTime.now();

        Duration duree = Duration.between(heureEntree, maintenant);

        if (duree.isNegative()) {
            return null;
        }

        long heures = duree.toHours();
        long minutes = duree.toMinutes() % 60;

        return new long[]{heures, minutes};
    }

    /**
     * Retourne une chaîne formatée avec les informations de tarif pour l'affichage
     * @param plaque Le numéro de plaque
     * @return Une chaîne formatée avec les détails du tarif, ou null si la voiture n'existe pas
     */
    public String getInformationsTarif(String plaque) {
        Voiture voiture = getVoitureParPlaque(plaque);
        if (voiture == null) {
            return null;
        }

        return getInformationsTarif(voiture);
    }

    /**
     * Retourne une chaîne formatée avec les informations de tarif pour l'affichage
     * @param voiture La voiture
     * @return Une chaîne formatée avec les détails du tarif
     */
    public String getInformationsTarif(Voiture voiture) {
        if (voiture == null || voiture.getHeureEntree() == null) {
            return "Informations non disponibles";
        }

        double tarif = calculerTarif(voiture);
        if (tarif < 0) {
            return "Erreur dans le calcul du tarif";
        }

        long[] duree = calculerDureeStationnement(voiture);
        String dureeStr;
        if (duree != null) {
            if (duree[0] > 0) {
                dureeStr = String.format("%d heure(s) et %d minute(s)", duree[0], duree[1]);
            } else {
                dureeStr = String.format("%d minute(s)", duree[1]);
            }
        } else {
            dureeStr = "Durée non calculable";
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String heureEntreeStr = voiture.getHeureEntree().format(formatter);

        return String.format(
            "Informations de stationnement :\n\n" +
            "Plaque : %s\n" +
            "Marque : %s\n" +
            "Modèle : %s\n" +
            "Heure d'entrée : %s\n" +
            "Durée de stationnement : %s\n" +
            "Tarif : %.2f unités\n",
            voiture.getPlaque(),
            voiture.getMarque(),
            voiture.getModele(),
            heureEntreeStr,
            dureeStr,
            tarif
        );
    }

    /**
     * Retourne le tarif formaté pour l'affichage dans un JTable ou un message
     * @param plaque Le numéro de plaque
     * @return Le tarif formaté (ex: "25.00 unités"), ou "N/A" si la voiture n'existe pas
     */
    public String getTarifFormate(String plaque) {
        double tarif = calculerTarif(plaque);
        if (tarif < 0) {
            return "N/A";
        }
        return String.format("%.2f unités", tarif);
    }

    /**
     * Retourne le tarif formaté pour l'affichage dans un JTable ou un message
     * @param voiture La voiture
     * @return Le tarif formaté (ex: "25.00 unités"), ou "N/A" si la voiture est invalide
     */
    public String getTarifFormate(Voiture voiture) {
        double tarif = calculerTarif(voiture);
        if (tarif < 0) {
            return "N/A";
        }
        return String.format("%.2f unités", tarif);
    }

    // ========== Méthodes de persistance des données ==========

    /**
     * Sauvegarde la liste des voitures dans un fichier JSON
     * Le fichier est créé dans le répertoire "data" à la racine du projet
     */
    public void sauvegarderDonnees() {
        try {
            // Créer le répertoire data s'il n'existe pas
            Path dataDir = Paths.get(DATA_DIR);
            if (!Files.exists(dataDir)) {
                Files.createDirectories(dataDir);
            }

            // Créer le fichier JSON
            StringBuilder json = new StringBuilder();
            json.append("{\n");
            json.append("  \"voitures\": [\n");

            for (int i = 0; i < voitures.size(); i++) {
                Voiture v = voitures.get(i);
                json.append("    {\n");
                json.append("      \"plaque\": \"").append(escapeJson(v.getPlaque())).append("\",\n");
                json.append("      \"marque\": \"").append(escapeJson(v.getMarque())).append("\",\n");
                json.append("      \"modele\": \"").append(escapeJson(v.getModele())).append("\",\n");
                
                if (v.getHeureEntree() != null) {
                    json.append("      \"heureEntree\": \"").append(v.getHeureEntree().format(DATE_FORMATTER)).append("\"\n");
                } else {
                    json.append("      \"heureEntree\": null\n");
                }

                if (i < voitures.size() - 1) {
                    json.append("    },\n");
                } else {
                    json.append("    }\n");
                }
            }

            json.append("  ]\n");
            json.append("}\n");

            // Écrire dans le fichier
            try (BufferedWriter writer = Files.newBufferedWriter(DATA_PATH)) {
                writer.write(json.toString());
            }

        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde des données: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Charge la liste des voitures depuis le fichier JSON
     * Appelée automatiquement au démarrage
     */
    public void chargerDonnees() {
        try {
            // Vérifier si le fichier existe
            if (!Files.exists(DATA_PATH)) {
                System.out.println("Aucun fichier de données trouvé. Démarrage avec une liste vide.");
                return;
            }

            // Lire le fichier
            List<String> lines = Files.readAllLines(DATA_PATH);
            String content = String.join("\n", lines);

            // Parser le JSON simple
            List<Voiture> voituresChargees = parserJson(content);

            // Remplacer la liste actuelle
            voitures.clear();
            voitures.addAll(voituresChargees);

            // Rafraîchir le tableau
            refreshTableModel();

            System.out.println("Données chargées avec succès: " + voitures.size() + " voiture(s)");

        } catch (IOException e) {
            System.err.println("Erreur lors du chargement des données: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Erreur lors du parsing des données: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Parse un fichier JSON simple pour extraire les voitures
     * @param jsonContent Le contenu JSON
     * @return Liste des voitures parsées
     */
    private List<Voiture> parserJson(String jsonContent) {
        List<Voiture> result = new ArrayList<>();

        try {
            // Parser simple pour JSON basique
            // Format attendu: {"voitures": [{"plaque": "...", "marque": "...", "modele": "...", "heureEntree": "..."}, ...]}

            // Trouver le début du tableau
            int startArray = jsonContent.indexOf("\"voitures\": [");
            if (startArray == -1) {
                return result;
            }

            int start = jsonContent.indexOf("[", startArray) + 1;
            int end = jsonContent.lastIndexOf("]");

            if (start <= 0 || end <= start) {
                return result;
            }

            String arrayContent = jsonContent.substring(start, end).trim();

            // Si le tableau est vide
            if (arrayContent.isEmpty()) {
                return result;
            }

            // Parser chaque objet voiture
            String[] objects = arrayContent.split("\\},\\s*\\{");
            
            for (String obj : objects) {
                // Nettoyer les accolades
                obj = obj.trim();
                if (obj.startsWith("{")) {
                    obj = obj.substring(1);
                }
                if (obj.endsWith("}")) {
                    obj = obj.substring(0, obj.length() - 1);
                }

                // Extraire les champs
                String plaque = extractJsonValue(obj, "plaque");
                String marque = extractJsonValue(obj, "marque");
                String modele = extractJsonValue(obj, "modele");
                String heureEntreeStr = extractJsonValue(obj, "heureEntree");

                // Parser l'heure d'entrée
                LocalDateTime heureEntree = null;
                if (heureEntreeStr != null && !heureEntreeStr.equals("null")) {
                    try {
                        heureEntree = LocalDateTime.parse(heureEntreeStr, DATE_FORMATTER);
                    } catch (Exception e) {
                        System.err.println("Erreur lors du parsing de la date: " + heureEntreeStr);
                        heureEntree = LocalDateTime.now();
                    }
                } else {
                    heureEntree = LocalDateTime.now();
                }

                // Créer la voiture
                Voiture voiture = new Voiture(plaque, marque, modele, heureEntree);
                result.add(voiture);
            }

        } catch (Exception e) {
            System.err.println("Erreur lors du parsing JSON: " + e.getMessage());
            e.printStackTrace();
        }

        return result;
    }

    /**
     * Extrait une valeur d'un objet JSON simple
     * @param jsonObject L'objet JSON sous forme de chaîne
     * @param key La clé à extraire
     * @return La valeur extraite (sans guillemets) ou null
     */
    private String extractJsonValue(String jsonObject, String key) {
        try {
            String searchKey = "\"" + key + "\":";
            int keyIndex = jsonObject.indexOf(searchKey);
            if (keyIndex == -1) {
                return null;
            }

            int valueStart = keyIndex + searchKey.length();
            // Ignorer les espaces
            while (valueStart < jsonObject.length() && 
                   (jsonObject.charAt(valueStart) == ' ' || jsonObject.charAt(valueStart) == '\t')) {
                valueStart++;
            }

            if (valueStart >= jsonObject.length()) {
                return null;
            }

            // Vérifier si c'est une chaîne (entre guillemets)
            if (jsonObject.charAt(valueStart) == '"') {
                valueStart++; // Passer le guillemet d'ouverture
                int valueEnd = jsonObject.indexOf('"', valueStart);
                if (valueEnd == -1) {
                    return null;
                }
                return unescapeJson(jsonObject.substring(valueStart, valueEnd));
            } else {
                // Valeur non-chaîne (null, nombre, etc.)
                int valueEnd = valueStart;
                while (valueEnd < jsonObject.length() && 
                       jsonObject.charAt(valueEnd) != ',' && 
                       jsonObject.charAt(valueEnd) != '\n' &&
                       jsonObject.charAt(valueEnd) != '}') {
                    valueEnd++;
                }
                String value = jsonObject.substring(valueStart, valueEnd).trim();
                return value.equals("null") ? null : value;
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de l'extraction de la valeur pour " + key + ": " + e.getMessage());
            return null;
        }
    }

    /**
     * Échappe les caractères spéciaux pour JSON
     * @param str La chaîne à échapper
     * @return La chaîne échappée
     */
    private String escapeJson(String str) {
        if (str == null) {
            return "";
        }
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }

    /**
     * Déséchappe les caractères spéciaux JSON
     * @param str La chaîne à déséchapper
     * @return La chaîne déséchappée
     */
    private String unescapeJson(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("\\\"", "\"")
                  .replace("\\\\", "\\")
                  .replace("\\n", "\n")
                  .replace("\\r", "\r")
                  .replace("\\t", "\t");
    }

    /**
     * Retourne le chemin du fichier de données
     * @return Le chemin absolu du fichier
     */
    public String getCheminFichierDonnees() {
        return DATA_PATH.toAbsolutePath().toString();
    }
}

