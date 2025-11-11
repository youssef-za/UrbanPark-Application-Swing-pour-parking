package com.parkingmanagementmodern.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Modèle représentant une voiture
 * Classe préparée pour être utilisée dans un JTable
 */
public class Voiture {
    private String plaque;
    private String marque;
    private String modele;
    private LocalDateTime heureEntree;

    // Formatter pour l'affichage de la date dans le tableau
    private static final DateTimeFormatter DATE_FORMATTER = 
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    /**
     * Constructeur par défaut
     */
    public Voiture() {
        this.heureEntree = LocalDateTime.now();
    }

    /**
     * Constructeur avec tous les paramètres
     * @param plaque La plaque d'immatriculation
     * @param marque La marque de la voiture
     * @param modele Le modèle de la voiture
     * @param heureEntree L'heure d'entrée dans le parking
     */
    public Voiture(String plaque, String marque, String modele, LocalDateTime heureEntree) {
        this.plaque = plaque;
        this.marque = marque;
        this.modele = modele;
        this.heureEntree = heureEntree != null ? heureEntree : LocalDateTime.now();
    }

    /**
     * Constructeur avec plaque, marque et modèle (heure d'entrée = maintenant)
     * @param plaque La plaque d'immatriculation
     * @param marque La marque de la voiture
     * @param modele Le modèle de la voiture
     */
    public Voiture(String plaque, String marque, String modele) {
        this.plaque = plaque;
        this.marque = marque;
        this.modele = modele;
        this.heureEntree = LocalDateTime.now();
    }

    // Getters et Setters

    /**
     * @return La plaque d'immatriculation
     */
    public String getPlaque() {
        return plaque;
    }

    /**
     * @param plaque La plaque d'immatriculation à définir
     */
    public void setPlaque(String plaque) {
        this.plaque = plaque;
    }

    /**
     * @return La marque de la voiture
     */
    public String getMarque() {
        return marque;
    }

    /**
     * @param marque La marque de la voiture à définir
     */
    public void setMarque(String marque) {
        this.marque = marque;
    }

    /**
     * @return Le modèle de la voiture
     */
    public String getModele() {
        return modele;
    }

    /**
     * @param modele Le modèle de la voiture à définir
     */
    public void setModele(String modele) {
        this.modele = modele;
    }

    /**
     * @return L'heure d'entrée dans le parking
     */
    public LocalDateTime getHeureEntree() {
        return heureEntree;
    }

    /**
     * @param heureEntree L'heure d'entrée dans le parking à définir
     */
    public void setHeureEntree(LocalDateTime heureEntree) {
        this.heureEntree = heureEntree != null ? heureEntree : LocalDateTime.now();
    }

    // Méthodes utilitaires pour JTable

    /**
     * Retourne l'heure d'entrée formatée pour l'affichage dans un tableau
     * @return L'heure d'entrée formatée en String
     */
    public String getHeureEntreeFormatee() {
        if (heureEntree == null) {
            return "";
        }
        return heureEntree.format(DATE_FORMATTER);
    }

    /**
     * Retourne un tableau d'objets représentant la voiture pour un JTable
     * Ordre : Plaque, Marque, Modèle, Heure d'entrée
     * @return Un tableau d'objets
     */
    public Object[] toTableRow() {
        return new Object[]{
            plaque != null ? plaque : "",
            marque != null ? marque : "",
            modele != null ? modele : "",
            getHeureEntreeFormatee()
        };
    }

    /**
     * Retourne les noms des colonnes pour un JTable
     * @return Un tableau de String avec les noms des colonnes
     */
    public static String[] getColumnNames() {
        return new String[]{"Plaque", "Marque", "Modèle", "Heure d'entrée"};
    }

    /**
     * Retourne les classes des colonnes pour un JTable
     * @return Un tableau de Class avec les types des colonnes
     */
    public static Class<?>[] getColumnClasses() {
        return new Class[]{String.class, String.class, String.class, String.class};
    }

    @Override
    public String toString() {
        return "Voiture{" +
                "plaque='" + plaque + '\'' +
                ", marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", heureEntree=" + (heureEntree != null ? getHeureEntreeFormatee() : "null") +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Voiture voiture = (Voiture) obj;
        return plaque != null ? plaque.equals(voiture.plaque) : voiture.plaque == null;
    }

    @Override
    public int hashCode() {
        return plaque != null ? plaque.hashCode() : 0;
    }
}

