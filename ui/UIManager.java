package ui;
import javax.swing.*;
import java.awt.event.ActionListener;

import model.Player;
import music.MusicPlayer;
import saveload.SaveManager;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.border.EmptyBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;

import buildings.Building;
import buildings.BuildingWithIcon;
import core.GameEngine;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/**
 * Manages the user interface for the Rent Tycoon game.
 * Handles all UI components, user interactions, and visual feedback.
 */
public class UIManager {
    // Color scheme
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185); // Blue
    private static final Color SECONDARY_COLOR = new Color(52, 152, 219); // Lighter blue
    private static final Color ACCENT_COLOR = new Color(231, 76, 60); // Red
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241); // Light gray
    private static final Color TEXT_COLOR = new Color(44, 62, 80); // Dark blue/gray
    private static final Color PANEL_COLOR = new Color(255, 255, 255); // White

    private JFrame frame;
    private JLabel statusLabel;
    private JTextArea gameLog;
    private JList<BuildingWithIcon> buildingList;
    private BuildingWithIcon[] buildingItems;
    private GameEngine gameEngine;
    private JLabel balanceLabel;
    private JLabel propertyCountLabel;
    private JLabel upgradedCountLabel;
    private JLabel rentLabel;
    private JLabel maintenanceLabel;
    private Font headerFont;
    private Font normalFont;
    private Font boldFont;
    private BufferedImage backgroundImage;

    private JLabel oldHouseCountLabel;
    private JLabel smallFlatCountLabel;
    private JLabel warehouseCountLabel;
    private JLabel officeSpaceCountLabel;
    private JLabel villaCountLabel;
    private JLabel luxuryPenthouseCountLabel;
    private JLabel shoppingMallCountLabel;
    private JLabel ownedHousesLabel;
    
    /**
     * Constructs a UIManager with the specified game engine.
     * Initializes the UI components and sets up the game interface.
     *
     * @param gameEngine The game engine that manages game logic and state
     */
    public UIManager(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        loadFonts();
        loadBackgroundImage();
        initialize();
    }

    /**
     * Loads custom or fallback fonts for consistent UI appearance.
     */
    private void loadFonts() {
        try {
            // Create fonts - use system fonts as fallback if custom fonts aren't available
            headerFont = new Font("Segoe UI", Font.BOLD, 22);
            normalFont = new Font("Segoe UI", Font.PLAIN, 14);
            boldFont = new Font("Segoe UI", Font.BOLD, 14);
        } catch (Exception e) {
            System.err.println("Error loading fonts: " + e.getMessage());
            // Use default fonts as fallback
            headerFont = new Font("Arial", Font.BOLD, 22);
            normalFont = new Font("Arial", Font.PLAIN, 14);
            boldFont = new Font("Arial", Font.BOLD, 14);
        }
    }

    /**
     * Attempts to load the background image for the UI.
     * If loading fails, the application will use fallback styling.
     */
    private void loadBackgroundImage() {
        try {
            // Try to load a background image - you'll need to create or provide this file
            backgroundImage = ImageIO.read(new File("images/background.jpg"));
        } catch (Exception e) {
            // If image can't be loaded, we'll handle it in the panel creation
            System.err.println("Background image could not be loaded: " + e.getMessage());
        }
    }

    /**
     * Creates a styled button with consistent appearance.
     * 
     * @param text Text to display on the button
     * @param bgColor Background color for the button
     * @return A styled JButton component
     */
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(boldFont);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new CompoundBorder(
            new LineBorder(new Color(
                Math.max(0, bgColor.getRed() - 20),
                Math.max(0, bgColor.getGreen() - 20),
                Math.max(0, bgColor.getBlue() - 20)
            ), 1),
            
                new EmptyBorder(8, 15, 8, 15)));
        
        // Button hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(
                    Math.min(bgColor.getRed() + 20, 255),
                    Math.min(bgColor.getGreen() + 20, 255),
                    Math.min(bgColor.getBlue() + 20, 255)));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    /**
     * Creates a panel with background image support.
     * The panel will show the background image with a semi-transparent overlay.
     * 
     * @param layout The layout manager to use for the panel
     * @return A JPanel with background image support
     */
    private JPanel createTransparentPanel(LayoutManager layout) {
        JPanel panel = new JPanel(layout) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
                g.setColor(new Color(255, 255, 255, 220)); // Semi-transparent white
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        return panel;
    }
    
    /**
     * Displays the difficulty selection screen and returns the user's choice.
     * 
     * @return The selected difficulty level (Easy, Medium, or Hard)
     */
    private String showDifficultySelectionScreen() {
        JDialog dialog = new JDialog((Frame) null, "Rent Tycoon - Select Difficulty", true);
        dialog.setSize(800, 600);
        
        // Create a panel with background
        JPanel mainPanel = createTransparentPanel(new BorderLayout());
        
        JLabel title = new JLabel("Choose Your Challenge", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(TEXT_COLOR);
        title.setBorder(new EmptyBorder(30, 0, 30, 0));
        mainPanel.add(title, BorderLayout.NORTH);
    
        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 30, 0));
        centerPanel.setOpaque(false);
        
        JButton easyBtn = createDifficultyButton("Easy", new Color(46, 204, 113), "For beginners: Start with more money, buildings cost less");
        JButton mediumBtn = createDifficultyButton("Medium", new Color(241, 196, 15), "Balanced challenge: Standard starting funds and costs");
        JButton hardBtn = createDifficultyButton("Hard", new Color(231, 76, 60), "For experts: Limited funds, higher maintenance costs");
    
        centerPanel.add(easyBtn);
        centerPanel.add(mediumBtn);
        centerPanel.add(hardBtn);
        centerPanel.setBorder(new EmptyBorder(40, 50, 40, 50));
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Add game description
        JLabel description = new JLabel(
            "<html><center>Welcome to Rent Tycoon! Buy properties, collect rent, and become a real estate mogul.<br>" +
            "Manage your buildings wisely to avoid bankruptcy and maximize profits.</center></html>", 
            SwingConstants.CENTER);
        description.setFont(normalFont);
        description.setBorder(new EmptyBorder(20, 50, 40, 50));
        mainPanel.add(description, BorderLayout.SOUTH);
    
        dialog.add(mainPanel);
        final String[] selectedLevel = {null};
        
        ActionListener levelChosen = e -> {
            selectedLevel[0] = ((JButton) e.getSource()).getText().split(" ")[0]; // Get just the difficulty name
            dialog.dispose();
        };
    
        easyBtn.addActionListener(levelChosen);
        mediumBtn.addActionListener(levelChosen);
        hardBtn.addActionListener(levelChosen);
    
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    
        return selectedLevel[0];
    }
    
    /**
     * Creates a styled button for the difficulty selection screen.
     * 
     * @param text Button text (difficulty level)
     * @param color Button background color
     * @param tooltip Tooltip text describing the difficulty
     * @return A styled JButton for the difficulty selection
     */
    private JButton createDifficultyButton(String text, Color color, String tooltip) {
        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.setOpaque(false);
        
        JButton button = new JButton(text);
        button.setFont(headerFont);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new CompoundBorder(
            new LineBorder(new Color(
                Math.max(0, color.getRed() - 20),
                Math.max(0, color.getGreen() - 20),
                Math.max(0, color.getBlue() - 20)
            ), 2),
            
                new EmptyBorder(15, 15, 15, 15)));
        button.setToolTipText(tooltip);
        
        // Button hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(
                    Math.min(color.getRed() + 20, 255),
                    Math.min(color.getGreen() + 20, 255),
                    Math.min(color.getBlue() + 20, 255)));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    /**
     * Initializes the main game interface after difficulty selection.
     * Sets up all UI components and starts the game.
     */
    private void initialize() {
        String difficulty = showDifficultySelectionScreen();
        if (difficulty == null) {
            System.exit(0); // If user closes the dialog
        }

        gameEngine.setDifficulty(difficulty);
        MusicPlayer musicPlayer = new MusicPlayer();
        musicPlayer.playLoop("/audios/Powerful-Trap-(chosic.com).wav"); 

        // Main game window
        frame = new JFrame("Rent Tycoon");
        frame.setSize(900, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Create a main panel with the background
        JPanel mainPanel = createTransparentPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        frame.setContentPane(mainPanel);

        // Game title and status panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("Rent Tycoon", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        headerPanel.add(titleLabel, BorderLayout.NORTH);
        
        statusLabel = new JLabel(gameEngine.getGameStatus(), SwingConstants.CENTER);
        statusLabel.setFont(boldFont);
        statusLabel.setForeground(TEXT_COLOR);
        statusLabel.setBorder(new EmptyBorder(10, 0, 10, 0));
        headerPanel.add(statusLabel, BorderLayout.CENTER);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Center panel with game log and building list
        JPanel centerPanel = new JPanel(new BorderLayout(15, 0));
        centerPanel.setOpaque(false);
        
        // Building list on the left
        buildingItems = new BuildingWithIcon[]{
            new BuildingWithIcon(new Building("Old House", 10000, 1000, 400, 0.2), "/images/old_house.png"),
            new BuildingWithIcon(new Building("Small Flat", 30000, 3000, 500, 0.18), "/images/small_flat.png"),
            new BuildingWithIcon(new Building("Warehouse", 50000, 6000, 1000, 0.15), "/images/warehouse.png"),
            new BuildingWithIcon(new Building("Office Space", 75000, 10000, 1500, 0.12), "/images/office_space.jpg"),
            new BuildingWithIcon(new Building("Villa", 150000, 25000, 4000, 0.1), "/images/villa.png"),
            new BuildingWithIcon(new Building("Luxury Penthouse", 500000, 100000, 20000, 0.08), "/images/penthouse.png"),
            new BuildingWithIcon(new Building("Shopping Mall", 1000000, 250000, 50000, 0.06), "/images/mall.png")
        };
        

        DefaultListModel<BuildingWithIcon> listModel = new DefaultListModel<>();
        for (BuildingWithIcon item : buildingItems) {
            listModel.addElement(item);
        }

        buildingList = new JList<>(listModel);
        buildingList.setCellRenderer(new BuildingListRenderer());
        
        JScrollPane buildingScroll = new JScrollPane(buildingList);
        buildingScroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
            "Available Properties",
            javax.swing.border.TitledBorder.CENTER,
            javax.swing.border.TitledBorder.TOP,
            boldFont,
            PRIMARY_COLOR));
        buildingScroll.setPreferredSize(new Dimension(280, 0));
        
        centerPanel.add(buildingScroll, BorderLayout.WEST);
        
        // Game log in the center
        gameLog = new JTextArea();
        gameLog.setEditable(false);
        gameLog.setFont(new Font("Consolas", Font.PLAIN, 20));
        gameLog.setBackground(new Color(250, 250, 250));
        gameLog.setBorder(new EmptyBorder(5, 5, 5, 5));
        gameLog.setLineWrap(true);
        gameLog.setWrapStyleWord(true);
        JScrollPane logScroll = new JScrollPane(gameLog);
        logScroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
            "Game Events",
            javax.swing.border.TitledBorder.CENTER,
            javax.swing.border.TitledBorder.TOP,
            boldFont,
            PRIMARY_COLOR));
        
        centerPanel.add(logScroll, BorderLayout.CENTER);
        
        // Statistics panel on the right
        JPanel statsPanel = createStatsPanel();
        centerPanel.add(statsPanel, BorderLayout.EAST);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Control panel at the bottom
        JPanel controlPanel = createControlPanel();
        mainPanel.add(controlPanel, BorderLayout.SOUTH);

        refreshStatus();
        frame.setLocationRelativeTo(null); // Center on screen
        frame.setVisible(true);
    }
    
    /**
     * Creates the statistics panel that displays game financial information.
     * 
     * @return A configured JPanel containing financial statistics
     */
    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));
        statsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
            "Financial Dashboard",
            javax.swing.border.TitledBorder.CENTER,
            javax.swing.border.TitledBorder.TOP,
            boldFont,
            PRIMARY_COLOR));
        statsPanel.setBackground(new Color(255, 255, 255));
        statsPanel.setPreferredSize(new Dimension(220, 0));
        
        // Icon for each statistic
        ImageIcon moneyIcon = createIcon("", 20);
        ImageIcon buildingIcon = createIcon("", 20);
        ImageIcon upgradeIcon = createIcon("", 20);
        ImageIcon incomeIcon = createIcon("", 20);
        ImageIcon costIcon = createIcon("", 20);
        
        balanceLabel = createStatsLabel(moneyIcon);
        propertyCountLabel = createStatsLabel(buildingIcon);
        upgradedCountLabel = createStatsLabel(upgradeIcon);
        rentLabel = createStatsLabel(incomeIcon);
        maintenanceLabel = createStatsLabel(costIcon);
        

        ImageIcon oldHouseIcon = createIcon("", 20);
        ImageIcon smallFlatIcon = createIcon("", 20);
        ImageIcon warehouseIcon = createIcon("", 20);
        ImageIcon officeSpaceIcon = createIcon("", 20);
        ImageIcon villaIcon = createIcon("", 20);
        ImageIcon luxuryPenthouseIcon = createIcon("", 20);
        ImageIcon shoppingMallIcon = createIcon("", 20);
        ImageIcon ownedHousesIcon = createIcon("", 20);

        oldHouseCountLabel = createStatsLabel(oldHouseIcon);
        smallFlatCountLabel = createStatsLabel(smallFlatIcon);
        warehouseCountLabel = createStatsLabel(warehouseIcon);
        officeSpaceCountLabel = createStatsLabel(officeSpaceIcon);
        villaCountLabel = createStatsLabel(villaIcon);
        luxuryPenthouseCountLabel = createStatsLabel(luxuryPenthouseIcon);
        shoppingMallCountLabel = createStatsLabel(shoppingMallIcon);
        ownedHousesLabel = createStatsLabel(ownedHousesIcon);

        // Add some padding between elements
        statsPanel.add(Box.createVerticalStrut(10));
        statsPanel.add(balanceLabel);
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(propertyCountLabel);
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(upgradedCountLabel);
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(rentLabel);
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(maintenanceLabel);
        statsPanel.add(Box.createVerticalStrut(10));
        
        //
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(ownedHousesLabel);
        
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(oldHouseCountLabel);
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(smallFlatCountLabel);
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(warehouseCountLabel);
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(officeSpaceCountLabel);
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(villaCountLabel);
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(luxuryPenthouseCountLabel);
        statsPanel.add(Box.createVerticalStrut(15));
        statsPanel.add(shoppingMallCountLabel);

        return statsPanel;
    }
    
    /**
     * Creates an icon from an emoji or text character.
     * 
     * @param emoji The emoji or text to convert to an icon
     * @param size The size of the icon
     * @return An ImageIcon containing the rendered emoji
     */
    private ImageIcon createIcon(String emoji, int size) {
        JLabel label = new JLabel(emoji);
        label.setFont(new Font("Segoe UI Emoji", Font.PLAIN, size));
        label.setSize(size, size);
        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics g = image.getGraphics();
        label.paint(g);
        g.dispose();
        return new ImageIcon(image);
    }
    
    /**
     * Creates a styled label for statistics display.
     * 
     * @param icon The icon to display with the label
     * @return A configured JLabel for statistics
     */
    private JLabel createStatsLabel(ImageIcon icon) {
        JLabel label = new JLabel();
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setIcon(icon);
        label.setIconTextGap(10);
        return label;
    }
    
    /**
     * Creates the control panel with game action buttons.
     * 
     * @return A configured JPanel containing game control buttons
     */
    private JPanel createControlPanel() {
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        controlPanel.setOpaque(false);
        controlPanel.setBorder(new EmptyBorder(10, 0, 5, 0));
        
        JButton buyButton = createStyledButton("Buy", new Color(46, 204, 113)); // Green
        JButton upgradeButton = createStyledButton("Upgrade", new Color(52, 152, 219)); // Blue
        JButton sellButton = createStyledButton("Sell", new Color(231, 76, 60)); // Red
        JButton nextTurnButton = createStyledButton("Next Turn", new Color(155, 89, 182)); // Purple
        JButton saveButton = createStyledButton("Save", new Color(243, 156, 18)); // Orange
        JButton loadButton = createStyledButton("Load", new Color(243, 156, 18)); // Orange

        controlPanel.add(buyButton);
        controlPanel.add(upgradeButton);
        controlPanel.add(sellButton);
        controlPanel.add(nextTurnButton);
        controlPanel.add(saveButton);
        controlPanel.add(loadButton);

        buyButton.addActionListener((ActionEvent e) -> {
            BuildingWithIcon selectedItem = buildingList.getSelectedValue();
            if (selectedItem == null) {
                showNotification("Please select a property first", Color.RED);
                return;
            }
        
            Building selected = selectedItem.getBuilding();
            if (selected != null && gameEngine.buyBuilding(copyOf(selected))) {
                gameLog.append(" Bought: " + selected.getName() + "\n");
                showPurchaseAnimation(selected.getName(), selectedItem.getIcon());
            } else {
                gameLog.append(" Not enough funds to buy " + selected.getName() + "\n");
                showNotification("Not enough funds!", Color.RED);
            }
            refreshStatus();
        });
        
        upgradeButton.addActionListener((ActionEvent e) -> {
            Building selected = getSelectedBuilding();
            if (selected == null) {
                showNotification("Please select a property first", Color.RED);
                return;
            }
            
            Building toUpgrade = gameEngine.gameState.getPlayer().getBuildings().stream()
                    .filter(b -> b.getName().equals(selected.getName()) && !b.isUpgraded())
                    .findFirst()
                    .orElse(null);
                    
            if (toUpgrade != null && gameEngine.upgradeBuilding(toUpgrade)) {
                gameLog.append("Upgraded: " + selected.getName() + "\n");
                showNotification(selected.getName() + " Upgraded!", new Color(52, 152, 219));
            } else if (toUpgrade == null) {
                gameLog.append("You don't own this building or it's already upgraded.\n");
                showNotification("Property unavailable for upgrade", Color.RED);
            } else {
                gameLog.append("Upgrade failed for " + selected.getName() + "\n");
                showNotification("Not enough funds for upgrade!", Color.RED);
            }
            refreshStatus();
        });

        sellButton.addActionListener((ActionEvent e) -> {
            Building selected = getSelectedBuilding();
            if (selected == null) {
                showNotification("Please select a property first", Color.RED);
                return;
            }
            
            Building toSell = gameEngine.gameState.getPlayer().getBuildings().stream()
                    .filter(b -> b.getName().equals(selected.getName()))
                    .findFirst()
                    .orElse(null);
                    
            if (toSell != null) {
                int confirm = JOptionPane.showConfirmDialog(frame,
                        "Do you want to sell " + selected.getName() + " for 70% of its cost?",
                        "Confirm Sale", JOptionPane.YES_NO_OPTION);
                        
                if (confirm == JOptionPane.YES_OPTION && gameEngine.sellBuilding(toSell)) {
                    gameLog.append("Sold: " + selected.getName() + "\n");
                    showNotification(selected.getName() + " Sold!", new Color(231, 76, 60));
                } else {
                    gameLog.append(" Sell canceled or failed.\n");
                }
            } else {
                gameLog.append("You don't own this building to sell.\n");
                showNotification("You don't own this property", Color.RED);
            }
            refreshStatus();
        });

        nextTurnButton.addActionListener((ActionEvent e) -> {
            if (!gameEngine.isGameOver()) {
                gameEngine.nextTurn();
                gameLog.append(" Turn ended. \n");
        
                ArrayList<String> logs = (ArrayList<String>) gameEngine.gameState.getPlayer().getLogs();
                if (!logs.isEmpty()) {
                    gameLog.append(logs.get(logs.size() - 1) + "\n");
                }
        
                if (gameEngine.isGameOver()) {
                    gameLog.append("Game Over! " + gameEngine.getWinner() + " \n");
                    showGameOverDialog(gameEngine.getWinner());
                } else {
                    showTurnAnimation();
                }
            }
            refreshStatus();
        });
        
        saveButton.addActionListener((ActionEvent e) -> {
            SaveManager.saveGame(gameEngine.gameState, "savegame.txt");
            gameLog.append(" Game saved successfully.\n");
            showNotification("Game Saved!", new Color(243, 156, 18));
        });

        loadButton.addActionListener((ActionEvent e) -> {
            try {
                gameEngine = new GameEngine(SaveManager.loadGame("savegame.txt"));
                gameLog.append(" Game loaded successfully.\n");
                showNotification("Game Loaded!", new Color(243, 156, 18));
                refreshStatus();
            } catch (Exception ex) {
                gameLog.append(" Error loading game: " + ex.getMessage() + "\n");
                showNotification("Error Loading Game!", Color.RED);
            }
        });

        return controlPanel;
    }
    
    /**
     * Updates all UI elements to reflect the current game state.
     * This should be called after any action that changes the game state.
     */
    private void refreshStatus() {
        Player player = gameEngine.gameState.getPlayer();
        balanceLabel.setText("Balance: " + formatMoney(player.getBalance()) + " AZN");
        propertyCountLabel.setText("Properties: " + player.getBuildings().size());
        upgradedCountLabel.setText("Upgraded: " + player.getBuildings().stream().filter(Building::isUpgraded).count());
        rentLabel.setText("Rent Income: " + formatMoney(player.getBuildings().stream().mapToInt(Building::getRent).sum()) + " AZN");
        maintenanceLabel.setText("Maintenance: " + formatMoney(player.getBuildings().stream().mapToInt(Building::getMaintenance).sum()) + " AZN");
        long oldHouseCount = player.getBuildings().stream().filter(b -> b.getName().equals("Old House")).count();
        long smallFlatCount = player.getBuildings().stream().filter(b -> b.getName().equals("Small Flat")).count();
        long warehouseCount = player.getBuildings().stream().filter(b -> b.getName().equals("Warehouse")).count();
        long officeSpaceCount = player.getBuildings().stream().filter(b -> b.getName().equals("Office Space")).count();
        long villaCount = player.getBuildings().stream().filter(b -> b.getName().equals("Villa")).count();
        long luxuryPenthouseCount = player.getBuildings().stream().filter(b -> b.getName().equals("Luxury Penthouse")).count();
        long shoppingMallCount = player.getBuildings().stream().filter(b -> b.getName().equals("Shopping Mall")).count();
        ownedHousesLabel.setText("Owned Houses");
        ownedHousesLabel.setHorizontalAlignment(SwingConstants.CENTER); // Center text
        ownedHousesLabel.setFont(new Font("SansSerif", Font.BOLD, 14)); // Bold, larger font
        ownedHousesLabel.setForeground(new Color(30, 122, 214)); 
        ownedHousesLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));
        oldHouseCountLabel.setText("Old House: " + oldHouseCount);
        smallFlatCountLabel.setText("Small Flat: " + smallFlatCount);
        warehouseCountLabel.setText("Warehouse: " + warehouseCount);
        officeSpaceCountLabel.setText("Office Space: " + officeSpaceCount);
        villaCountLabel.setText("Villa: " + villaCount);
        luxuryPenthouseCountLabel.setText("Luxury Penthouse: " + luxuryPenthouseCount);
        shoppingMallCountLabel.setText("Shopping Mall: " + shoppingMallCount);
        statusLabel.setText(gameEngine.getGameStatus());
        
        // Auto scroll to bottom of game log
        gameLog.setCaretPosition(gameLog.getDocument().getLength());
    }
    
    /**
     * Formats a monetary amount for display.
     * Large numbers are converted to K (thousands) or M (millions) format.
     *
     * @param amount The amount to format
     * @return A formatted string representation of the amount
     */
    private String formatMoney(int amount) {
        if (amount >= 1000000) {
            return String.format("%.2fM", amount / 1000000.0);
        } else if (amount >= 1000) {
            return String.format("%.1fK", amount / 1000.0);
        } else {
            return String.valueOf(amount);
        }
    }
    
    /**
     * Displays an animation when a property is purchased.
     * Shows a temporary window with the building name and icon.
     *
     * @param buildingName Name of the purchased building
     * @param icon Icon representing the building
     */
    private void showPurchaseAnimation(String buildingName, ImageIcon icon) {
        JWindow animationWindow = new JWindow();
        animationWindow.setBackground(new Color(0, 0, 0, 0));

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new CompoundBorder(
            new LineBorder(new Color(46, 204, 113), 3),
            new EmptyBorder(15, 15, 15, 15)
        ));
        panel.setBackground(new Color(255, 255, 255, 230));

        JLabel label = new JLabel(buildingName + " Purchased!", icon, JLabel.CENTER);
        label.setHorizontalTextPosition(JLabel.CENTER);
        label.setVerticalTextPosition(JLabel.BOTTOM);
        label.setFont(new Font("Segoe UI", Font.BOLD, 20));
        label.setForeground(new Color(46, 204, 113));

        panel.add(label, BorderLayout.CENTER);
        animationWindow.add(panel);
        animationWindow.setSize(300, 300);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        animationWindow.setLocation(screenSize.width / 2 - 150, screenSize.height / 2 - 150);

        animationWindow.setVisible(true);

        // Animate the window's opacity
        Timer fadeTimer = new Timer(50, null);
        final float[] opacity = {0.0f};
        
        fadeTimer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                opacity[0] += 0.1f;
                if (opacity[0] >= 1.0f) {
                    opacity[0] = 1.0f;
                    fadeTimer.stop();
                    
                    // After showing fully, start the timer to dispose
                    new Timer(1500, ev -> {
                        // Fade out
                        Timer fadeOutTimer = new Timer(50, null);
                        final float[] outOpacity = {1.0f};
                        
                        fadeOutTimer.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent evt) {
                                outOpacity[0] -= 0.1f;
                                if (outOpacity[0] <= 0.0f) {
                                    fadeOutTimer.stop();
                                    animationWindow.dispose();
                                } else {
                                    panel.setBackground(new Color(255, 255, 255, (int)(230 * outOpacity[0])));
                                    animationWindow.repaint();
                                }
                            }
                        });
                        fadeOutTimer.start();
                    }).start();
                }
                
                panel.setBackground(new Color(255, 255, 255, (int)(230 * opacity[0])));
                animationWindow.repaint();
            }
        });
        
        fadeTimer.start();
    }
    
    /**
     * Displays an animation when moving to the next turn.
     * Shows a temporary window with turn transition information.
     */
    private void showTurnAnimation() {
        JWindow animationWindow = new JWindow();
        animationWindow.setBackground(new Color(0, 0, 0, 0));

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new CompoundBorder(
            new LineBorder(new Color(155, 89, 182), 3),
            new EmptyBorder(15, 15, 15, 15)
        ));
        panel.setBackground(new Color(255, 255, 255, 230));

        JLabel label = new JLabel("Next Turn", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 32));
        label.setForeground(new Color(155, 89, 182));

        JLabel detailLabel = new JLabel("Collecting rent and paying maintenance...", SwingConstants.CENTER);
        detailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        detailLabel.setForeground(new Color(100, 100, 100));
        
        panel.add(label, BorderLayout.CENTER);
        panel.add(detailLabel, BorderLayout.SOUTH);
        
        animationWindow.add(panel);
        animationWindow.setSize(400, 200);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        animationWindow.setLocation(screenSize.width / 2 - 200, screenSize.height / 2 - 100);

        animationWindow.setVisible(true);
        
        // Automatically close after 1.5 seconds
        new Timer(1500, e -> animationWindow.dispose()).start();
    }
    
    /**
     * Displays a notification message to the user.
     * Shows a temporary window with a message in the specified color.
     *
     * @param message The message to display
     * @param color The color of the notification background
     */
    private void showNotification(String message, Color color) {
        JWindow notificationWindow = new JWindow(frame);
        
        JLabel notificationLabel = new JLabel(message);
        notificationLabel.setFont(boldFont);
        notificationLabel.setForeground(Color.WHITE);
        notificationLabel.setBorder(new EmptyBorder(10, 20, 10, 20));
        notificationLabel.setBackground(color);
        notificationLabel.setOpaque(true);
        
        notificationWindow.add(notificationLabel);
        notificationWindow.pack();
        
        // Position at the top center of the frame
        Point frameLocation = frame.getLocationOnScreen();
        notificationWindow.setLocation(
            frameLocation.x + frame.getWidth()/2 - notificationWindow.getWidth()/2, 
            frameLocation.y + 50);
        
        notificationWindow.setVisible(true);
        
        // Fade out and close after delay
        new Timer(1500, e -> {
            notificationWindow.dispose();
        }).start();
    }
    
    /**
     * Shows the game over dialog with final game statistics.
     * 
     * @param winner Text describing the game outcome
     */
    private void showGameOverDialog(String winner) {
        JDialog gameOverDialog = new JDialog(frame, "Game Over", true);
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        JLabel titleLabel = new JLabel("Game Over!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titleLabel.setForeground(new Color(44, 62, 80));
        
        JLabel resultLabel = new JLabel(winner, SwingConstants.CENTER);
        resultLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        
        JLabel statsLabel = new JLabel(getGameStatsSummary(), SwingConstants.CENTER);
        statsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JButton closeButton = createStyledButton("Close", ACCENT_COLOR);
        closeButton.addActionListener(e -> gameOverDialog.dispose());
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(resultLabel, BorderLayout.CENTER);
        panel.add(statsLabel, BorderLayout.SOUTH);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.add(closeButton);
        panel.add(buttonPanel, BorderLayout.PAGE_END);
        
        gameOverDialog.add(panel);
        gameOverDialog.pack();
        gameOverDialog.setLocationRelativeTo(frame);
        gameOverDialog.setVisible(true);
    }
    
    /**
     * Creates a formatted HTML summary of the final game statistics.
     * 
     * @return HTML string containing game statistics
     */
    private String getGameStatsSummary() {
        Player player = gameEngine.gameState.getPlayer();
        int totalBuildings = player.getBuildings().size();
        int upgradeCount = (int) player.getBuildings().stream().filter(Building::isUpgraded).count();
        int totalTurns = gameEngine.gameState.getTurn();
        
        return String.format("<html><center>Final Stats:<br>Balance: %s AZN<br>Properties: %d (Upgraded: %d)<br>Total Turns: %d</center></html>", 
            formatMoney(player.getBalance()), totalBuildings, upgradeCount, totalTurns);
    }

    /**
     * Gets the currently selected building from the building list.
     * 
     * @return The selected Building object, or null if none is selected
     */
    private Building getSelectedBuilding() {
        BuildingWithIcon selectedItem = buildingList.getSelectedValue();
        return selectedItem != null ? selectedItem.getBuilding() : null;
    }

    /**
     * Creates a deep copy of a Building object.
     * 
     * @param b The Building to copy
     * @return A new Building with the same properties
     */
    private Building copyOf(Building b) {
        return new Building(b.getName(), b.getCost(), b.getRent(), b.getMaintenance(), b.upgradeRate);
    }
    
    /**
     * Custom renderer for the building list that displays building details with icons.
     * Provides visual indication of building ownership and selection status.
     */
    private class BuildingListRenderer extends JPanel implements ListCellRenderer<BuildingWithIcon> {
        private JLabel iconLabel = new JLabel();
        private JLabel nameLabel = new JLabel();
        private JLabel priceLabel = new JLabel();
        private JLabel rentLabel = new JLabel();
        private JLabel maintenanceLabel = new JLabel();

        /**
         * Constructs a new BuildingListRenderer with the layout for displaying building information.
         */
        public BuildingListRenderer() {
            setLayout(new BorderLayout(10, 5));
            setBorder(new EmptyBorder(8, 8, 8, 8));
            
            iconLabel.setPreferredSize(new Dimension(80, 60));
            iconLabel.setHorizontalAlignment(JLabel.CENTER);
            
            nameLabel.setFont(boldFont);
            nameLabel.setForeground(TEXT_COLOR);
            
            priceLabel.setFont(normalFont);
            priceLabel.setForeground(SECONDARY_COLOR);
            
            rentLabel.setFont(normalFont);
            rentLabel.setForeground(ACCENT_COLOR);
            
            maintenanceLabel.setFont(normalFont);
            maintenanceLabel.setForeground(new Color(255, 186, 0));

            JPanel textPanel = new JPanel(new GridLayout(4, 1));
            textPanel.setOpaque(false);
            textPanel.add(nameLabel);
            textPanel.add(priceLabel);
            textPanel.add(rentLabel);
            textPanel.add(maintenanceLabel);
            
            add(iconLabel, BorderLayout.WEST);
            add(textPanel, BorderLayout.CENTER);
        }
        
        /**
         * Configures and returns a component for rendering a BuildingWithIcon in the list.
         * 
         * @param list The JList being rendered
         * @param value The BuildingWithIcon to render
         * @param index The cell index
         * @param isSelected True if the cell is selected
         * @param cellHasFocus True if the cell has focus
         * @return A component configured to display the building
         */
        @Override
        public Component getListCellRendererComponent(
                JList<? extends BuildingWithIcon> list, BuildingWithIcon value, 
                int index, boolean isSelected, boolean cellHasFocus) {
            
            // Set the icon, resizing if needed
            ImageIcon originalIcon = value.getIcon();
            Image img = originalIcon.getImage().getScaledInstance(70, 50, Image.SCALE_SMOOTH);
            iconLabel.setIcon(new ImageIcon(img));
            
            // Set the text values
            Building building = value.getBuilding();
            nameLabel.setText(building.getName());
            priceLabel.setText("Price: " + formatMoney(building.getCost()) + " AZN");
            rentLabel.setText("Rent: " + formatMoney(building.getRent()) + " AZN");
            maintenanceLabel.setText("Maintenance: " + formatMoney(building.getMaintenance()) + " AZN");
            // Highlight if selected
            if (isSelected) {
                setBackground(new Color(230, 240, 250));
                setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY_COLOR, 1),
                    BorderFactory.createEmptyBorder(7, 7, 7, 7)));
            } else {
                setBackground(PANEL_COLOR);
                setBorder(new EmptyBorder(8, 8, 8, 8));
            }
            
            // Check if player owns this building type
            Player player = gameEngine.gameState.getPlayer();
            boolean isOwned = player.getBuildings().stream()
                .anyMatch(b -> b.getName().equals(building.getName()));
            
            if (isOwned) {
                nameLabel.setText(building.getName() + " ✓");
            }
            
            setOpaque(true);
            return this;
        }
    }
}