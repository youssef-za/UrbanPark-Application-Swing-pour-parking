package com.parkingmanagementmodern.view;

import com.parkingmanagementmodern.model.User;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Fenêtre de connexion avec interface moderne
 */
public class LoginFrame extends JFrame {
    private JTextField fieldUsername;
    private JPasswordField fieldPassword;
    private JButton btnLogin;
    private List<User> users;
    
    // Couleurs modernes et douces
    private static final Color PRIMARY_COLOR = new Color(100, 149, 237); // Bleu doux
    private static final Color PRIMARY_DARK = new Color(70, 130, 180); // Bleu foncé
    private static final Color GLASS_COLOR = new Color(255, 255, 255, 220); // Blanc semi-transparent
    private static final Color GLASS_BORDER = new Color(255, 255, 255, 150);
    private static final Color TEXT_PRIMARY = new Color(51, 51, 51);
    private static final Color TEXT_SECONDARY = new Color(102, 102, 102);

    public LoginFrame() {
        initializeUsers();
        initializeComponents();
        setupLayout();
    }

    /**
     * Initialise la liste des utilisateurs en mémoire
     */
    private void initializeUsers() {
        users = new ArrayList<>();
        // Ajouter les utilisateurs par défaut
        users.add(new User("admin", "1234"));
        users.add(new User("user", "abcd"));
    }

    private void initializeComponents() {
        setTitle("Parking Management Modern - Connexion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(false);
    }

    private void setupLayout() {
        // Panel principal avec fond dégradé
        JPanel mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Dégradé de fond
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(245, 245, 250),
                    getWidth(), getHeight(), new Color(230, 230, 240)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
            }
        };
        mainPanel.setOpaque(false);
        mainPanel.setBorder(new EmptyBorder(40, 40, 40, 40));

        // Panel de contenu avec glassmorphism
        JPanel contentPanel = createContentPanel();
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private JPanel createContentPanel() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Dégradé glassmorphism
                GradientPaint glassGradient = new GradientPaint(
                    0, 0, new Color(GLASS_COLOR.getRed(), GLASS_COLOR.getGreen(), GLASS_COLOR.getBlue(), 240),
                    0, getHeight(), new Color(GLASS_COLOR.getRed(), GLASS_COLOR.getGreen(), GLASS_COLOR.getBlue(), 200)
                );
                g2d.setPaint(glassGradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                
                // Ombre portée
                g2d.setColor(new Color(0, 0, 0, 30));
                g2d.fillRoundRect(4, 4, getWidth(), getHeight(), 25, 25);
                
                // Bordure glassmorphism
                g2d.setStroke(new BasicStroke(2f));
                g2d.setColor(GLASS_BORDER);
                g2d.drawRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 25, 25);
                
                g2d.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(50, 40, 50, 40));

        // Titre
        JLabel titleLabel = new JLabel("🔐 Connexion");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(new EmptyBorder(0, 0, 30, 0));

        // Panel de formulaire
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Label et champ Username
        JLabel labelUsername = new JLabel("👤 Nom d'utilisateur :");
        labelUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelUsername.setForeground(TEXT_PRIMARY);
        fieldUsername = createStyledTextField();
        fieldUsername.setPreferredSize(new Dimension(250, 40));

        // Label et champ Password
        JLabel labelPassword = new JLabel("🔒 Mot de passe :");
        labelPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelPassword.setForeground(TEXT_PRIMARY);
        fieldPassword = createStyledPasswordField();
        fieldPassword.setPreferredSize(new Dimension(250, 40));

        // Permettre la connexion avec Entrée
        fieldPassword.addActionListener(e -> performLogin());

        // Layout du formulaire
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(labelUsername, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(fieldUsername, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        formPanel.add(labelPassword, gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(fieldPassword, gbc);

        // Bouton Login
        btnLogin = createStyledButton("🚀 Se connecter", PRIMARY_COLOR, PRIMARY_DARK);
        btnLogin.addActionListener(e -> performLogin());
        btnLogin.setPreferredSize(new Dimension(250, 45));

        // Panel pour le bouton
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 20));
        buttonPanel.setOpaque(false);
        buttonPanel.add(btnLogin);

        // Assemblage
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 210), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        field.setOpaque(true);
        field.setBackground(Color.WHITE);
        return field;
    }

    private JPasswordField createStyledPasswordField() {
        JPasswordField field = new JPasswordField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 210), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        field.setOpaque(true);
        field.setBackground(Color.WHITE);
        return field;
    }

    private JButton createStyledButton(String text, Color baseColor, Color darkColor) {
        class StyledButton extends JButton {
            private boolean isHovered = false;
            private boolean isPressed = false;
            private final Color baseColor;
            private final Color darkColor;

            public StyledButton(String text, Color baseColor, Color darkColor) {
                super(text);
                this.baseColor = baseColor;
                this.darkColor = darkColor;
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                Color startColor = baseColor;
                Color endColor = darkColor;

                if (isPressed) {
                    startColor = darkColor.darker();
                    endColor = baseColor.darker();
                } else if (isHovered) {
                    startColor = new Color(
                        Math.min(255, baseColor.getRed() + 20),
                        Math.min(255, baseColor.getGreen() + 20),
                        Math.min(255, baseColor.getBlue() + 20)
                    );
                    endColor = new Color(
                        Math.min(255, darkColor.getRed() + 20),
                        Math.min(255, darkColor.getGreen() + 20),
                        Math.min(255, darkColor.getBlue() + 20)
                    );
                }

                // Dégradé pour le fond
                GradientPaint gradient = new GradientPaint(
                    0, 0, startColor,
                    0, getHeight(), endColor
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

                // Ombre portée
                g2d.setColor(new Color(0, 0, 0, 40));
                g2d.fillRoundRect(3, 3, getWidth(), getHeight(), 30, 30);

                // Bordure subtile
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.setColor(new Color(255, 255, 255, 100));
                g2d.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 30, 30);

                g2d.dispose();
                super.paintComponent(g);
            }
        }

        StyledButton button = new StyledButton(text, baseColor, darkColor);

        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(12, 40, 12, 40));
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Animation hover
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                button.isHovered = true;
                button.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.isHovered = false;
                button.repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                button.isPressed = true;
                button.repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                button.isPressed = false;
                button.repaint();
            }
        });

        return button;
    }

    /**
     * Effectue la vérification de connexion
     */
    private void performLogin() {
        String username = fieldUsername.getText().trim();
        String password = new String(fieldPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez remplir tous les champs.",
                "Champs vides",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Vérifier les identifiants
        boolean loginSuccess = false;
        for (User user : users) {
            if (user.matches(username, password)) {
                loginSuccess = true;
                break;
            }
        }

        if (loginSuccess) {
            JOptionPane.showMessageDialog(this,
                "Login successful",
                "Connexion réussie",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Ouvrir MainFrame
            SwingUtilities.invokeLater(() -> {
                MainFrame mainFrame = new MainFrame();
                mainFrame.setVisible(true);
                this.dispose(); // Fermer la fenêtre de login
            });
        } else {
            JOptionPane.showMessageDialog(this,
                "Nom d'utilisateur ou mot de passe incorrect",
                "Erreur de connexion",
                JOptionPane.ERROR_MESSAGE);
            
            // Réinitialiser le champ password
            fieldPassword.setText("");
            fieldPassword.requestFocus();
        }
    }
}

