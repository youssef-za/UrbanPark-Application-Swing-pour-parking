package com.parkingmanagementmodern.model;

/**
 * Modèle représentant un utilisateur
 */
public class User {
    private String username;
    private String password;

    /**
     * Constructeur pour initialiser un utilisateur
     * @param username Le nom d'utilisateur
     * @param password Le mot de passe
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * @return Le nom d'utilisateur
     */
    public String getUsername() {
        return username;
    }

    /**
     * @return Le mot de passe
     */
    public String getPassword() {
        return password;
    }

    /**
     * Vérifie si les identifiants correspondent
     * @param username Le nom d'utilisateur à vérifier
     * @param password Le mot de passe à vérifier
     * @return true si les identifiants correspondent, false sinon
     */
    public boolean matches(String username, String password) {
        return this.username != null && this.password != null &&
               this.username.equals(username) && this.password.equals(password);
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                '}';
    }
}

