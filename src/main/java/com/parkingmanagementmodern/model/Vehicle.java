package com.parkingmanagementmodern.model;

import java.time.LocalDateTime;

/**
 * Modèle représentant un véhicule
 */
public class Vehicle {
    private String id;
    private String licensePlate;
    private String type; // Voiture, Moto, Camion, etc.
    private LocalDateTime entryTime;
    private String spotNumber;

    public Vehicle() {
        this.entryTime = LocalDateTime.now();
    }

    public Vehicle(String id, String licensePlate, String type) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.type = type;
        this.entryTime = LocalDateTime.now();
    }

    public Vehicle(String id, String licensePlate, String type, String spotNumber) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.type = type;
        this.spotNumber = spotNumber;
        this.entryTime = LocalDateTime.now();
    }

    // Getters et Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public String getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(String spotNumber) {
        this.spotNumber = spotNumber;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "id='" + id + '\'' +
                ", licensePlate='" + licensePlate + '\'' +
                ", type='" + type + '\'' +
                ", spotNumber='" + spotNumber + '\'' +
                ", entryTime=" + entryTime +
                '}';
    }
}

