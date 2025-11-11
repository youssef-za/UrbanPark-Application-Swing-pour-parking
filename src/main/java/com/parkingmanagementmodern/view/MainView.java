package com.parkingmanagementmodern.view;

import com.parkingmanagementmodern.controller.MainController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Vue principale de l'application avec interface moderne
 */
public class MainView extends JFrame {
    private MainController controller;
    private JPanel mainPanel;
    private JPanel headerPanel;
    private JPanel contentPanel;
    private JPanel footerPanel;

    // Couleurs modernes et douces
    private static final Color PRIMARY_COLOR = new Color(100, 149, 237); // Bleu doux
    private static final Color SECONDARY_COLOR = new Color(255, 182, 193); // Rose doux
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 250); // Gris très clair
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(51, 51, 51);
    private static final Color TEXT_SECONDARY = new Color(102, 102, 102);

    public MainView() {
        controller = new MainController();
        initializeComponents();
        setupLayout();
        applyModernStyling();
    }

    private void initializeComponents() {
        setTitle("Parking Management Modern");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(800, 600));

        // Panel principal avec layout moderne
        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);

        // Header
        headerPanel = createHeaderPanel();
        
        // Content
        contentPanel = createContentPanel();
        
        // Footer
        footerPanel = createFooterPanel();

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(PRIMARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panel.setPreferredSize(new Dimension(0, 100));

        // Titre
        JLabel titleLabel = new JLabel("Parking Management Modern");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.LEFT);

        // Sous-titre
        JLabel subtitleLabel = new JLabel("Gestion moderne de parking");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        subtitleLabel.setHorizontalAlignment(SwingConstants.LEFT);

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(subtitleLabel, BorderLayout.CENTER);

        panel.add(titlePanel, BorderLayout.WEST);

        return panel;
    }

    private JPanel createContentPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.BOTH;

        // Card 1: Gestion des véhicules
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.5;
        gbc.weighty = 0.5;
        panel.add(createCard("Véhicules", "Gérer les véhicules en stationnement", 
            new Color(135, 206, 250)), gbc);

        // Card 2: Places de parking
        gbc.gridx = 1;
        gbc.gridy = 0;
        panel.add(createCard("Places", "Gérer les places de parking", 
            new Color(144, 238, 144)), gbc);

        // Card 3: Statistiques
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(createCard("Statistiques", "Voir les statistiques", 
            new Color(255, 182, 193)), gbc);

        // Card 4: Paramètres
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(createCard("Paramètres", "Configurer l'application", 
            new Color(221, 160, 221)), gbc);

        return panel;
    }

    private JPanel createCard(String title, String description, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(accentColor.getRed(), accentColor.getGreen(), 
                accentColor.getBlue(), 50), 1),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Effet d'ombre simulé avec bordure
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 0, 0, 10), 1),
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accentColor),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
            )
        ));

        // Titre
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(TEXT_PRIMARY);

        // Description
        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLabel.setForeground(TEXT_SECONDARY);

        // Icône (simulée avec un cercle coloré)
        JPanel iconPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(accentColor);
                g2d.fillOval(0, 0, 60, 60);
                g2d.dispose();
            }
        };
        iconPanel.setPreferredSize(new Dimension(60, 60));
        iconPanel.setOpaque(false);

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setOpaque(false);
        textPanel.add(titleLabel, BorderLayout.NORTH);
        textPanel.add(Box.createVerticalStrut(10), BorderLayout.CENTER);
        textPanel.add(descLabel, BorderLayout.SOUTH);

        card.add(iconPanel, BorderLayout.NORTH);
        card.add(Box.createVerticalStrut(15), BorderLayout.CENTER);
        card.add(textPanel, BorderLayout.SOUTH);

        // Action au clic
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JOptionPane.showMessageDialog(card, 
                    "Ouverture de: " + title, 
                    "Information", 
                    JOptionPane.INFORMATION_MESSAGE);
            }

            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBackground(new Color(250, 250, 255));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBackground(CARD_COLOR);
            }
        });

        return card;
    }

    private JPanel createFooterPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(new Color(240, 240, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel footerLabel = new JLabel("© 2024 Parking Management Modern - Application de gestion de parking");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footerLabel.setForeground(TEXT_SECONDARY);

        panel.add(footerLabel);

        return panel;
    }

    private void setupLayout() {
        // Configuration responsive avec GridBagLayout déjà en place
    }

    private void applyModernStyling() {
        // Configuration globale des composants Swing
        UIManager.put("Button.background", PRIMARY_COLOR);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.font", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("Button.border", BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }

    public MainController getController() {
        return controller;
    }
}

