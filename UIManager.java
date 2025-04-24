import javax.swing.*;
import java.awt.event.ActionListener;

import model.Building;
import model.Player;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class UIManager {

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

    

    public UIManager(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        initialize();
    }

    private JButton createLevelButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 22));
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        return button;
    }
    
    private String showDifficultySelectionScreen() {
        JDialog dialog = new JDialog((Frame) null, "Select Difficulty", true);
        dialog.setSize(800, 600); // Same as your main frame
        dialog.setLayout(new BorderLayout());
    
        JLabel title = new JLabel("Choose Your Challenge", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        dialog.add(title, BorderLayout.NORTH);
    
        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        JButton easyBtn = createLevelButton("Easy", new Color(144, 238, 144));
        JButton mediumBtn = createLevelButton("Medium", new Color(255, 215, 0));
        JButton hardBtn = createLevelButton("Hard", new Color(255, 99, 71));
    
        centerPanel.add(easyBtn);
        centerPanel.add(mediumBtn);
        centerPanel.add(hardBtn);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(100, 50, 100, 50));
    
        dialog.add(centerPanel, BorderLayout.CENTER);
    
        final String[] selectedLevel = {null};
        ActionListener levelChosen = e -> {
            selectedLevel[0] = ((JButton) e.getSource()).getText();
            dialog.dispose();
        };
    
        easyBtn.addActionListener(levelChosen);
        mediumBtn.addActionListener(levelChosen);
        hardBtn.addActionListener(levelChosen);
    
        dialog.setLocationRelativeTo(null); // center on screen
        dialog.setVisible(true);
    
        return selectedLevel[0];
    }
    
    private void initialize() {
        String difficulty = showDifficultySelectionScreen();
        if (difficulty == null) {
            System.exit(0); // If user closes the dialog
        }

        gameEngine.setDifficulty(difficulty); // You must create this method in GameEngine
        MusicPlayer musicPlayer = new MusicPlayer();


        musicPlayer.playLoop("audios\\Powerful-Trap-(chosic.com).wav"); 
        frame = new JFrame("Rent Tycoon");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Statistik Panel
        JPanel statsPanel = new JPanel(new GridLayout(5, 1));
        statsPanel.setBorder(BorderFactory.createTitledBorder("📊 Statistics"));

        balanceLabel = new JLabel();
        propertyCountLabel = new JLabel();
        upgradedCountLabel = new JLabel();
        rentLabel = new JLabel();
        maintenanceLabel = new JLabel();

        statsPanel.add(balanceLabel);
        statsPanel.add(propertyCountLabel);
        statsPanel.add(upgradedCountLabel);
        statsPanel.add(rentLabel);
        statsPanel.add(maintenanceLabel);

        frame.add(statsPanel, BorderLayout.EAST);

        statusLabel = new JLabel(gameEngine.getGameStatus());
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(statusLabel, BorderLayout.NORTH);
        gameLog = new JTextArea();
        gameLog.setEditable(false);
        JScrollPane logScroll = new JScrollPane(gameLog);
        frame.add(logScroll, BorderLayout.CENTER);
        gameLog.setFont(new Font("Arial", Font.BOLD, 30));
        gameLog.setBackground(new Color(45, 52, 54));
        gameLog.setForeground(new Color(0, 195, 255));
        buildingItems = new BuildingWithIcon[]{
                new BuildingWithIcon(new Building("Old House", 10000, 1000, 200, 0.2), "images\\old_house.png"),
                new BuildingWithIcon(new Building("Small Flat", 25000, 2500, 400, 0.3), "images\\small_flat.png"),
                new BuildingWithIcon(new Building("Office Space", 50000, 5000, 800, 0.4), "images\\pexels-photo-269077.jpeg"),
                new BuildingWithIcon(new Building("Old", 10000, 1000, 200, 0.2), "images\\old_house.png"),
                new BuildingWithIcon(new Building("Small Flat", 25000, 2500, 400, 0.3), "images\\small_flat.png"),
                new BuildingWithIcon(new Building("Office Space", 50000, 5000, 800, 0.4), "images\\pexels-photo-269077.jpeg")
        };

        DefaultListModel<BuildingWithIcon> listModel = new DefaultListModel<>();
        for (BuildingWithIcon item : buildingItems) {
            listModel.addElement(item);
        }

        buildingList = new JList<>(listModel);
        buildingList.setCellRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            JLabel iconLabel = new JLabel(value.getIcon());
            JLabel textLabel = new JLabel(value.toString());
        
            panel.add(iconLabel, BorderLayout.WEST);
            panel.add(textLabel, BorderLayout.CENTER);
        
            if (isSelected) {
                panel.setBackground(new Color(200, 220, 255));
                panel.setOpaque(true);
            }
        
            return panel;
        });
        
        

        JScrollPane buildingScroll = new JScrollPane(buildingList);
        buildingScroll.setPreferredSize(new Dimension(220, 0));
        frame.add(buildingScroll, BorderLayout.WEST);

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        JButton buyButton = new JButton("Buy");
        JButton upgradeButton = new JButton("Upgrade");
        JButton sellButton = new JButton("Sell");
        JButton nextTurnButton = new JButton("Next Turn");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");

        controlPanel.add(buyButton);
        controlPanel.add(upgradeButton);
        controlPanel.add(sellButton);
        controlPanel.add(nextTurnButton);
        controlPanel.add(saveButton);
        controlPanel.add(loadButton);

        frame.add(controlPanel, BorderLayout.SOUTH);
        buyButton.addActionListener((ActionEvent e) -> {
            BuildingWithIcon selectedItem = buildingList.getSelectedValue();
            if (selectedItem == null) return;
        
            Building selected = selectedItem.getBuilding();
            if (selected != null && gameEngine.buyBuilding(copyOf(selected))) {
                gameLog.append(" Bought: " + selected.getName() + "\n");
        
                showPurchaseAnimation(selected.getName(), selectedItem.getIcon());
            } else {
                gameLog.append(" Not enough funds to buy " + selected.getName() + "\n");
            }
            refreshStatus();
        });
        

        upgradeButton.addActionListener((ActionEvent e) -> {
            Building selected = getSelectedBuilding();
            Building toUpgrade = gameEngine.gameState.getPlayer().getBuildings().stream()
                    .filter(b -> b.getName().equals(selected.getName()) && !b.isUpgraded())
                    .findFirst()
                    .orElse(null);
            if (toUpgrade != null && gameEngine.upgradeBuilding(toUpgrade)) {
                gameLog.append("Upgraded: " + selected.getName() + "\n");
            } else {
                gameLog.append("Upgrade failed for " + selected.getName() + "\n");
            }
            refreshStatus();
        });

        sellButton.addActionListener((ActionEvent e) -> {
            Building selected = getSelectedBuilding();
            Building toSell = gameEngine.gameState.getPlayer().getBuildings().stream()
                    .filter(b -> b.getName().equals(selected.getName()))
                    .findFirst()
                    .orElse(null);
            if (toSell != null) {
                int confirm = JOptionPane.showConfirmDialog(frame,
                        "Do you want to sell " + selected.getName() + " for 70% of its cost?",
                        "Confirm Sell", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION && gameEngine.sellBuilding(toSell)) {
                    gameLog.append("Sold: " + selected.getName() + "\n");
                } else {
                    gameLog.append(" Sell canceled or failed.\n");
                }
            } else {
                gameLog.append("You don't own this building to sell.\n");
            }
            refreshStatus();
        });

        nextTurnButton.addActionListener((ActionEvent e) -> {
            if (!gameEngine.isGameOver()) {
                gameEngine.nextTurn();
                gameLog.append("Turn ended.\n");
        
                ArrayList<String> logs = (ArrayList<String>) gameEngine.gameState.getPlayer().getLogs();
                if (!logs.isEmpty()) {
                    gameLog.append(logs.get(logs.size() - 1) + "\n");
                }
        
                if (gameEngine.isGameOver()) {
                    gameLog.append("Game Over! " + gameEngine.getWinner() + "\n");
                }
            }
            refreshStatus();
        });
        

        saveButton.addActionListener((ActionEvent e) -> {
            SaveManager.saveGame(gameEngine.gameState, "savegame.txt");
            gameLog.append(" Game saved.\n");
        });

        loadButton.addActionListener((ActionEvent e) -> {
            gameEngine = new GameEngine(SaveManager.loadGame("savegame.txt"));
            gameLog.append("Game loaded.\n");
            refreshStatus();
        });

        frame.setVisible(true);
    }
private void refreshStatus() {
    Player player = gameEngine.gameState.getPlayer();
    balanceLabel.setText("Balance: " + player.getBalance() + " AZN");
    propertyCountLabel.setText(" Properties: " + player.getBuildings().size());
    upgradedCountLabel.setText(" Upgraded: " + player.getBuildings().stream().filter(Building::isUpgraded).count());
    rentLabel.setText("Rent This Turn: " + player.getBuildings().stream().mapToInt(Building::getRent).sum() + " AZN");
    maintenanceLabel.setText("Maintenance: " + player.getBuildings().stream().mapToInt(Building::getMaintenance).sum() + " AZN");

    statusLabel.setText(gameEngine.getGameStatus());
}
private void showPurchaseAnimation(String buildingName, ImageIcon icon) {
    JWindow animationWindow = new JWindow();

    JLabel label = new JLabel(buildingName + " Bought!", icon, JLabel.CENTER);
    label.setHorizontalTextPosition(JLabel.CENTER);
    label.setVerticalTextPosition(JLabel.BOTTOM);
    label.setFont(new Font("Arial", Font.BOLD, 18));
    label.setForeground(new Color(0, 128, 0));

    animationWindow.getContentPane().add(label);
    animationWindow.setSize(250, 250);

    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    animationWindow.setLocation(screenSize.width / 2 - 125, screenSize.height / 2 - 125);

    animationWindow.setVisible(true);

    new Timer(1500, e -> animationWindow.dispose()).start();
    

}



    private Building getSelectedBuilding() {
        BuildingWithIcon selectedItem = buildingList.getSelectedValue();
        return selectedItem != null ? selectedItem.getBuilding() : null;
    }

    private Building copyOf(Building b) {
        return new Building(b.getName(), b.getCost(), b.getRent(), b.getMaintenance(), b.upgradeRate);
    }
}
