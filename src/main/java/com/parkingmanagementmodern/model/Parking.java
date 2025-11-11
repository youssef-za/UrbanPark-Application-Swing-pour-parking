package com.parkingmanagementmodern.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Modèle représentant un parking
 */
public class Parking {
    private List<Vehicle> vehicles;
    private int totalSpots;
    private String name;

    public Parking() {
        this.vehicles = new ArrayList<>();
        this.totalSpots = 100; // Par défaut
        this.name = "Parking Principal";
    }

    public Parking(String name, int totalSpots) {
        this.vehicles = new ArrayList<>();
        this.name = name;
        this.totalSpots = totalSpots;
    }

    /**
     * Ajoute un véhicule au parking
     * @param vehicle Le véhicule à ajouter
     * @return true si l'ajout a réussi, false si le parking est plein
     */
    public boolean addVehicle(Vehicle vehicle) {
        if (vehicles.size() < totalSpots) {
            vehicles.add(vehicle);
            return true;
        }
        return false;
    }

    /**
     * Retire un véhicule du parking
     * @param vehicleId L'identifiant du véhicule
     * @return true si le retrait a réussi, false sinon
     */
    public boolean removeVehicle(String vehicleId) {
        return vehicles.removeIf(v -> v.getId().equals(vehicleId));
    }

    /**
     * Récupère un véhicule par son identifiant
     * @param vehicleId L'identifiant du véhicule
     * @return Le véhicule trouvé ou null
     */
    public Vehicle getVehicle(String vehicleId) {
        return vehicles.stream()
                .filter(v -> v.getId().equals(vehicleId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Récupère le nombre de places disponibles
     * @return Le nombre de places disponibles
     */
    public int getAvailableSpots() {
        return totalSpots - vehicles.size();
    }

    /**
     * Récupère le nombre de véhicules stationnés
     * @return Le nombre de véhicules
     */
    public int getOccupiedSpots() {
        return vehicles.size();
    }

    // Getters et Setters
    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    public int getTotalSpots() {
        return totalSpots;
    }

    public void setTotalSpots(int totalSpots) {
        this.totalSpots = totalSpots;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

