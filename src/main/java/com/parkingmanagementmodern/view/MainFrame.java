package com.parkingmanagementmodern.view;

import com.parkingmanagementmodern.controller.ParkingController;
import com.parkingmanagementmodern.model.Voiture;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Frame principale avec interface moderne et glassmorphism
 * Affiche les voitures dans un JTable stylé avec gestion complète
 */
public class MainFrame extends JFrame {
    private ParkingController controller;
    private JTable table;
    private JScrollPane scrollPane;
    private JPanel mainPanel;
    private JPanel headerPanel;
    private JPanel searchPanel;
    private JPanel contentPanel;
    private JPanel buttonPanel;
    private JButton btnAjouter;
    private JButton btnSupprimer;
    private JButton btnRechercher;
    private JTextField fieldRecherche;

    // Couleurs modernes et douces
    private static final Color PRIMARY_COLOR = new Color(100, 149, 237); // Bleu doux
    private static final Color PRIMARY_DARK = new Color(70, 130, 180); // Bleu foncé
    private static final Color SECONDARY_COLOR = new Color(255, 182, 193); // Rose doux
    private static final Color SUCCESS_COLOR = new Color(144, 238, 144); // Vert doux
    private static final Color SUCCESS_DARK = new Color(124, 218, 124); // Vert foncé
    private static final Color DANGER_COLOR = new Color(255, 99, 71); // Rouge corail
    private static final Color DANGER_DARK = new Color(220, 80, 60); // Rouge foncé
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 250);
    private static final Color GLASS_COLOR = new Color(255, 255, 255, 200); // Blanc semi-transparent amélioré
    private static final Color GLASS_BORDER = new Color(255, 255, 255, 100); // Bordure glassmorphism
    private static final Color TABLE_ROW_EVEN = new Color(250, 248, 255); // Pastel violet très clair
    private static final Color TABLE_ROW_ODD = new Color(255, 252, 250); // Pastel rose très clair
    private static final Color TABLE_HEADER_START = new Color(100, 149, 237); // Début dégradé header
    private static final Color TABLE_HEADER_END = new Color(135, 206, 250); // Fin dégradé header
    private static final Color TEXT_PRIMARY = new Color(51, 51, 51);
    private static final Color TEXT_SECONDARY = new Color(102, 102, 102);

    public MainFrame() {
        controller = new ParkingController();
        initializeComponents();
        setupLayout();
        applyModernStyling();
    }

    private void initializeComponents() {
        setTitle("Parking Management Modern - Gestion des Voitures");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(800, 550));
        
        // Permettre le redimensionnement
        setResizable(true);

        // Panel principal avec fond dégradé
        mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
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

        // Header avec glassmorphism
        headerPanel = createHeaderPanel();
        
        // Panel de recherche
        searchPanel = createSearchPanel();
        
        // Content avec tableau
        contentPanel = createContentPanel();
        
        // Panel de boutons
        buttonPanel = createButtonPanel();

        // Panel central qui contient recherche et contenu
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(contentPanel, BorderLayout.CENTER);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Dégradé de fond pour glassmorphism amélioré
                GradientPaint glassGradient = new GradientPaint(
                    0, 0, new Color(GLASS_COLOR.getRed(), GLASS_COLOR.getGreen(), GLASS_COLOR.getBlue(), 220),
                    0, getHeight(), new Color(GLASS_COLOR.getRed(), GLASS_COLOR.getGreen(), GLASS_COLOR.getBlue(), 150)
                );
                g2d.setPaint(glassGradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 0, 0);
                
                // Bordure glassmorphism subtile
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.setColor(GLASS_BORDER);
                g2d.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);
                
                // Ombre portée subtile
                g2d.setColor(new Color(0, 0, 0, 15));
                g2d.fillRect(0, getHeight() - 2, getWidth(), 2);
                
                g2d.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(25, 30, 25, 30));
        panel.setPreferredSize(new Dimension(0, 100));

        // Titre
        JLabel titleLabel = new JLabel("Gestion des Voitures");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(TEXT_PRIMARY);

        // Sous-titre
        JLabel subtitleLabel = new JLabel("Liste des véhicules en stationnement");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_SECONDARY);

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(Box.createVerticalStrut(5), BorderLayout.CENTER);
        titlePanel.add(subtitleLabel, BorderLayout.SOUTH);

        panel.add(titlePanel, BorderLayout.WEST);

        return panel;
    }

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Glassmorphism subtil
                g2d.setColor(new Color(GLASS_COLOR.getRed(), GLASS_COLOR.getGreen(), GLASS_COLOR.getBlue(), 120));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2d.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(15, 30, 15, 30));

        // Panel interne pour le contenu
        JPanel contentPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        contentPanel.setOpaque(false);

        // Label
        JLabel labelRecherche = new JLabel("🔍 Rechercher par plaque :");
        labelRecherche.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelRecherche.setForeground(TEXT_PRIMARY);

        // Champ de recherche
        fieldRecherche = createStyledTextField();
        fieldRecherche.setPreferredSize(new Dimension(250, 38));
        fieldRecherche.setToolTipText("Entrez le numéro de plaque d'immatriculation");

        // Permettre la recherche avec la touche Entrée
        fieldRecherche.addActionListener(e -> rechercherVoiture());

        // Bouton Rechercher avec icône
        btnRechercher = createStyledButtonWithIcon("Rechercher", PRIMARY_COLOR, PRIMARY_DARK, "🔎");
        btnRechercher.addActionListener(e -> rechercherVoiture());

        contentPanel.add(labelRecherche);
        contentPanel.add(fieldRecherche);
        contentPanel.add(btnRechercher);

        panel.add(contentPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createContentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 30, 20, 30));

        // Créer le tableau
        table = createStyledTable();
        
        // ScrollPane avec style
        scrollPane = new JScrollPane(table);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        
        // Styliser la scrollbar
        styleScrollBar(scrollPane);

        // Panel glassmorphism amélioré pour le tableau
        JPanel tableContainer = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Dégradé glassmorphism amélioré
                GradientPaint glassGradient = new GradientPaint(
                    0, 0, new Color(GLASS_COLOR.getRed(), GLASS_COLOR.getGreen(), GLASS_COLOR.getBlue(), 220),
                    0, getHeight(), new Color(GLASS_COLOR.getRed(), GLASS_COLOR.getGreen(), GLASS_COLOR.getBlue(), 180)
                );
                g2d.setPaint(glassGradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                
                // Ombre portée améliorée
                g2d.setColor(new Color(0, 0, 0, 25));
                g2d.fillRoundRect(3, 3, getWidth(), getHeight(), 20, 20);
                
                // Bordure glassmorphism
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.setColor(GLASS_BORDER);
                g2d.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 20, 20);
                
                g2d.dispose();
            }
        };
        tableContainer.setOpaque(false);
        tableContainer.setBorder(new EmptyBorder(15, 15, 15, 15));
        tableContainer.add(scrollPane, BorderLayout.CENTER);

        panel.add(tableContainer, BorderLayout.CENTER);

        return panel;
    }

    private JTable createStyledTable() {
        // Créer le tableau avec le modèle du contrôleur
        JTable jTable = new JTable(controller.getTableModel()) {
            @Override
            public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                
                // Couleurs alternées pour les lignes
                if (isRowSelected(row)) {
                    c.setBackground(new Color(PRIMARY_COLOR.getRed(), PRIMARY_COLOR.getGreen(), PRIMARY_COLOR.getBlue(), 100));
                    c.setForeground(TEXT_PRIMARY);
                } else {
                    c.setBackground(row % 2 == 0 ? TABLE_ROW_EVEN : TABLE_ROW_ODD);
                    c.setForeground(TEXT_PRIMARY);
                }
                
                // Centrer le texte
                if (c instanceof JLabel) {
                    ((JLabel) c).setHorizontalAlignment(SwingConstants.CENTER);
                }
                
                return c;
            }
        };

        // Configuration du tableau
        jTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        jTable.setRowHeight(35);
        jTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        jTable.setShowGrid(false);
        jTable.setIntercellSpacing(new Dimension(0, 0));
        jTable.setFillsViewportHeight(true);
        jTable.setOpaque(false);

        // Renderer personnalisé pour centrer le texte
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(SwingConstants.CENTER);
                return c;
            }
        };
        
        // Appliquer le renderer à toutes les colonnes
        for (int i = 0; i < jTable.getColumnCount(); i++) {
            jTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        // Styliser l'en-tête avec dégradé
        JTableHeader header = jTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 15));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 50));
        header.setReorderingAllowed(false);
        
        // Header avec dégradé personnalisé
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {
                JLabel label = new JLabel(value != null ? value.toString() : "") {
                    @Override
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2d = (Graphics2D) g.create();
                        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        
                        // Dégradé pour le header
                        GradientPaint gradient = new GradientPaint(
                            0, 0, TABLE_HEADER_START,
                            0, getHeight(), TABLE_HEADER_END
                        );
                        g2d.setPaint(gradient);
                        g2d.fillRect(0, 0, getWidth(), getHeight());
                        
                        g2d.dispose();
                        super.paintComponent(g);
                    }
                };
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setForeground(Color.WHITE);
                label.setFont(new Font("Segoe UI", Font.BOLD, 15));
                label.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
                return label;
            }
        });

        return jTable;
    }

    private void styleScrollBar(JScrollPane scrollPane) {
        JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
        JScrollBar horizontalScrollBar = scrollPane.getHorizontalScrollBar();

        // Styliser la scrollbar verticale
        verticalScrollBar.setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = new Color(PRIMARY_COLOR.getRed(), PRIMARY_COLOR.getGreen(), PRIMARY_COLOR.getBlue(), 150);
                this.trackColor = new Color(240, 240, 245);
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private JButton createZeroButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                button.setMinimumSize(new Dimension(0, 0));
                button.setMaximumSize(new Dimension(0, 0));
                return button;
            }

            @Override
            protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(thumbColor);
                g2d.fillRoundRect(thumbBounds.x + 2, thumbBounds.y + 2, 
                    thumbBounds.width - 4, thumbBounds.height - 4, 10, 10);
                g2d.dispose();
            }

            @Override
            protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(trackColor);
                g2d.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
                g2d.dispose();
            }
        });

        // Styliser la scrollbar horizontale
        horizontalScrollBar.setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = new Color(PRIMARY_COLOR.getRed(), PRIMARY_COLOR.getGreen(), PRIMARY_COLOR.getBlue(), 150);
                this.trackColor = new Color(240, 240, 245);
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private JButton createZeroButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                button.setMinimumSize(new Dimension(0, 0));
                button.setMaximumSize(new Dimension(0, 0));
                return button;
            }

            @Override
            protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(thumbColor);
                g2d.fillRoundRect(thumbBounds.x + 2, thumbBounds.y + 2, 
                    thumbBounds.width - 4, thumbBounds.height - 4, 10, 10);
                g2d.dispose();
            }

            @Override
            protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(trackColor);
                g2d.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
                g2d.dispose();
            }
        });
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Glassmorphism subtil
                g2d.setColor(new Color(GLASS_COLOR.getRed(), GLASS_COLOR.getGreen(), GLASS_COLOR.getBlue(), 150));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 0, 0);
                g2d.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 30, 30, 30));

        // Bouton Ajouter avec icône
        btnAjouter = createStyledButtonWithIcon("➕ Ajouter Voiture", SUCCESS_COLOR, SUCCESS_DARK, "➕");
        btnAjouter.addActionListener(e -> ouvrirDialogueAjouter());

        // Bouton Supprimer avec icône
        btnSupprimer = createStyledButtonWithIcon("🗑️ Supprimer Voiture", DANGER_COLOR, DANGER_DARK, "🗑️");
        btnSupprimer.addActionListener(e -> supprimerVoitureSelectionnee());

        panel.add(btnAjouter);
        panel.add(btnSupprimer);

        return panel;
    }

    private JButton createStyledButton(String text, Color baseColor, Color hoverColor) {
        // Classe interne pour les boutons stylés avec animations
        class StyledButton extends JButton {
            private boolean isHovered = false;
            private boolean isPressed = false;
            private final Color baseColor;
            private final Color hoverColor;

            public StyledButton(String text, Color baseColor, Color hoverColor) {
                super(text);
                this.baseColor = baseColor;
                this.hoverColor = hoverColor;
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color currentColor = baseColor;
                if (isPressed) {
                    currentColor = currentColor.darker();
                } else if (isHovered) {
                    currentColor = hoverColor;
                }

                // Fond arrondi
                g2d.setColor(currentColor);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

                // Ombre
                g2d.setColor(new Color(0, 0, 0, 30));
                g2d.fillRoundRect(2, 2, getWidth(), getHeight(), 25, 25);

                g2d.dispose();
                super.paintComponent(g);
            }
        }

        StyledButton button = new StyledButton(text, baseColor, hoverColor);

        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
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

    private JButton createStyledButtonWithIcon(String text, Color baseColor, Color darkColor, String icon) {
        // Classe interne pour les boutons stylés avec animations et dégradés
        class StyledButton extends JButton {
            private boolean isHovered = false;
            private boolean isPressed = false;
            private final Color baseColor;
            private final Color darkColor;
            private final String icon;

            public StyledButton(String text, Color baseColor, Color darkColor, String icon) {
                super(text);
                this.baseColor = baseColor;
                this.darkColor = darkColor;
                this.icon = icon;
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

                // Ombre portée améliorée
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

        StyledButton button = new StyledButton(text, baseColor, darkColor, icon);

        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(14, 35, 14, 35));
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Animation hover avec transition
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

    private void ouvrirDialogueAjouter() {
        // Créer un dialogue personnalisé avec glassmorphism
        JDialog dialog = new JDialog(this, "Ajouter une Voiture", true);
        dialog.setSize(450, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);

        // Panel principal du dialogue
        JPanel dialogPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Fond glassmorphism
                g2d.setColor(GLASS_COLOR);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2d.dispose();
            }
        };
        dialogPanel.setOpaque(false);
        dialogPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Formulaire
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Champ Plaque
        JLabel labelPlaque = new JLabel("Plaque d'immatriculation :");
        labelPlaque.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelPlaque.setForeground(TEXT_PRIMARY);
        JTextField fieldPlaque = createStyledTextField();

        // Champ Marque
        JLabel labelMarque = new JLabel("Marque :");
        labelMarque.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelMarque.setForeground(TEXT_PRIMARY);
        JTextField fieldMarque = createStyledTextField();

        // Champ Modèle
        JLabel labelModele = new JLabel("Modèle :");
        labelModele.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelModele.setForeground(TEXT_PRIMARY);
        JTextField fieldModele = createStyledTextField();

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(labelPlaque, gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(fieldPlaque, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(labelMarque, gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(fieldMarque, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        formPanel.add(labelModele, gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        formPanel.add(fieldModele, gbc);

        // Boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setOpaque(false);

        JButton btnValider = createStyledButton("Valider", SUCCESS_COLOR, 
            new Color(SUCCESS_COLOR.getRed(), SUCCESS_COLOR.getGreen(), SUCCESS_COLOR.getBlue(), 200));
        btnValider.addActionListener(e -> {
            String plaque = fieldPlaque.getText().trim();
            String marque = fieldMarque.getText().trim();
            String modele = fieldModele.getText().trim();

            if (plaque.isEmpty() || marque.isEmpty() || modele.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, 
                    "Veuillez remplir tous les champs.", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (controller.ajouterVoiture(plaque, marque, modele)) {
                JOptionPane.showMessageDialog(dialog, 
                    "Voiture ajoutée avec succès !", 
                    "Succès", 
                    JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, 
                    "Une voiture avec cette plaque existe déjà.", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton btnAnnuler = createStyledButton("Annuler", TEXT_SECONDARY, 
            new Color(TEXT_SECONDARY.getRed(), TEXT_SECONDARY.getGreen(), TEXT_SECONDARY.getBlue(), 200));
        btnAnnuler.addActionListener(e -> dialog.dispose());

        buttonPanel.add(btnValider);
        buttonPanel.add(btnAnnuler);

        dialogPanel.add(formPanel, BorderLayout.CENTER);
        dialogPanel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setContentPane(dialogPanel);
        dialog.setVisible(true);
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 210), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        field.setOpaque(true);
        field.setBackground(Color.WHITE);
        field.setPreferredSize(new Dimension(200, 35));
        return field;
    }

    private void rechercherVoiture() {
        String plaque = fieldRecherche.getText().trim();
        
        if (plaque.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez entrer un numéro de plaque.", 
                "Champ vide", 
                JOptionPane.WARNING_MESSAGE);
            fieldRecherche.requestFocus();
            return;
        }

        // Rechercher la voiture
        Voiture voiture = controller.getVoitureParPlaque(plaque);
        
        if (voiture == null) {
            // Voiture non trouvée
            JOptionPane.showMessageDialog(this, 
                "Voiture non trouvée", 
                "Résultat de la recherche", 
                JOptionPane.INFORMATION_MESSAGE);
            fieldRecherche.selectAll();
            fieldRecherche.requestFocus();
        } else {
            // Afficher les informations de la voiture
            String informations = controller.getInformationsTarif(voiture);
            
            // Créer un message dialog personnalisé avec glassmorphism
            JDialog infoDialog = new JDialog(this, "Informations de la Voiture", true);
            infoDialog.setSize(500, 400);
            infoDialog.setLocationRelativeTo(this);
            infoDialog.setResizable(false);

            JPanel dialogPanel = new JPanel(new BorderLayout()) {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    
                    // Fond glassmorphism
                    g2d.setColor(GLASS_COLOR);
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                    g2d.dispose();
                }
            };
            dialogPanel.setOpaque(false);
            dialogPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

            // Texte des informations
            JTextArea textArea = new JTextArea(informations);
            textArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            textArea.setForeground(TEXT_PRIMARY);
            textArea.setOpaque(false);
            textArea.setEditable(false);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            textArea.setBorder(new EmptyBorder(10, 10, 10, 10));

            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setOpaque(false);
            scrollPane.getViewport().setOpaque(false);
            scrollPane.setBorder(BorderFactory.createEmptyBorder());

            // Bouton Fermer
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            buttonPanel.setOpaque(false);
            JButton btnFermer = createStyledButton("Fermer", PRIMARY_COLOR, 
                new Color(PRIMARY_COLOR.getRed(), PRIMARY_COLOR.getGreen(), PRIMARY_COLOR.getBlue(), 200));
            btnFermer.addActionListener(e -> infoDialog.dispose());
            buttonPanel.add(btnFermer);

            dialogPanel.add(scrollPane, BorderLayout.CENTER);
            dialogPanel.add(buttonPanel, BorderLayout.SOUTH);

            infoDialog.setContentPane(dialogPanel);
            infoDialog.setVisible(true);
        }
    }

    private void supprimerVoitureSelectionnee() {
        int selectedRow = table.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "Veuillez sélectionner une voiture à supprimer.", 
                "Aucune sélection", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Récupérer la plaque de la ligne sélectionnée
        String plaque = (String) table.getValueAt(selectedRow, 0);
        
        int confirmation = JOptionPane.showConfirmDialog(this, 
            "Êtes-vous sûr de vouloir supprimer la voiture avec la plaque " + plaque + " ?", 
            "Confirmation", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.QUESTION_MESSAGE);

        if (confirmation == JOptionPane.YES_OPTION) {
            if (controller.supprimerVoiture(plaque)) {
                JOptionPane.showMessageDialog(this, 
                    "Voiture supprimée avec succès !", 
                    "Succès", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Erreur lors de la suppression.", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void setupLayout() {
        // Layout déjà configuré dans initializeComponents
    }

    private void applyModernStyling() {
        // Styling appliqué dans les méthodes de création
    }

    public ParkingController getController() {
        return controller;
    }
}

