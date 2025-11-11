package com.parkingmanagementmodern.controller;

import com.parkingmanagementmodern.model.Parking;
import com.parkingmanagementmodern.model.Vehicle;

/**
 * Contrôleur principal de l'application
 * Gère la logique métier et la coordination entre les vues et les modèles
 */
public class MainController {
    private Parking parking;

    public MainController() {
        this.parking = new Parking();
    }

    /**
     * Initialise le contrôleur
     */
    public void initialize() {
        // Initialisation de la logique métier
    }

    /**
     * Ajoute un véhicule au parking
     * @param vehicle Le véhicule à ajouter
     * @return true si l'ajout a réussi, false sinon
     */
    public boolean addVehicle(Vehicle vehicle) {
        return parking.addVehicle(vehicle);
    }

    /**
     * Retire un véhicule du parking
     * @param vehicleId L'identifiant du véhicule
     * @return true si le retrait a réussi, false sinon
     */
    public boolean removeVehicle(String vehicleId) {
        return parking.removeVehicle(vehicleId);
    }

    /**
     * Récupère le nombre de places disponibles
     * @return Le nombre de places disponibles
     */
    public int getAvailableSpots() {
        return parking.getAvailableSpots();
    }

    /**
     * Récupère le nombre total de places
     * @return Le nombre total de places
     */
    public int getTotalSpots() {
        return parking.getTotalSpots();
    }

    public Parking getParking() {
        return parking;
    }
}

