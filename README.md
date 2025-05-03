# 🏙️ Rent Tycoon

**Rent Tycoon** is a property management game built with Java and Swing, where players buy, upgrade, and manage buildings while competing against a wealthy opponent—Kamran Holding.

##  Github Repository URL
https://github.com/ADA-SITE-CSCI-1202/team-project-team_13

---

## 🕹️ Gameplay Features

- 💰 **Buy & Upgrade Buildings**  
  Invest in properties like Villas, Warehouses, Shopping Malls, and more.

- 🏗️ **Upgrade Strategy**  
  Upgrade buildings to increase rent income.

- 🧾 **Balance Management**  
  Pay maintenance, collect rent, and avoid bankruptcy.

- 🌪️ **Random Events**  
  - **BonusRentEvent** – one building gives you extra rent.  
  - **EarthquakeEvent** – you lose a random building.  
  - **EmergencyMaintenanceEvent** – sudden high maintenance costs.  
  - **KamranBoostEvent** – your opponent gains wealth.
  - **MarketCrashEvent** – your total property value drops, causing significant financial loss.
  - **PropertyTaxEvent** – you pay extra tax based on your property portfolio value.

- 🧠 **Opponent: Kamran Holding**  
  Competes with passive wealth growth and score comparison.

---

## 🧱 Buildings Overview

| Building            | Cost     | Rent    | Maintenance | Upgrade Rate |
|---------------------|----------|---------|-------------|---------------|
| Old House           | 10,000   | 1,000   | 400         | 20%           |
| Small Flat          | 30,000   | 3,000   | 500         | 18%           |
| Warehouse           | 50,000   | 6,000   | 1,000       | 15%           |
| Office Space        | 75,000   | 10,000  | 1,500       | 12%           |
| Villa               | 150,000  | 25,000  | 4,000       | 10%           |
| Luxury Penthouse    | 500,000  | 100,000 | 20,000      | 8%            |
| Shopping Mall       | 1,000,000| 250,000 | 50,000      | 6%            |

---


## 🧩 Technologies Used

- Java 17
- Java Swing (UI)
- OOP Principles, 
- Exception Handling
- Java Stream API & Lambda
- File I/O for Save/Load 

## Team Allocation

| Team Member               | Role         | Contribution (%) |
|---------------------------|--------------|------------------|
| Rahman Karimov            | Team Leader  | 33.34            |
| Khizri Sakhrayev          | Developer    | 33.33            |
| Susan Hajiyeva            | Designer     | 33.33            |
| Veysal Sariyev            |              | 0                |


## Class Diagram
```mermaid
classDiagram

%% ===== core package =====
class Game {
    +main(String[] args)
}

class GameEngine {
    -String difficulty
    +GameEngine(GameState)
    +boolean buyBuilding(Building)
    +boolean upgradeBuilding(Building)
    +boolean sellBuilding(Building)
    +void nextTurn()
    +void setDifficulty(String)
    +boolean isGameOver()
    +String getGameStatus()
    +String getWinner()
}

class GameState {
    -int turn
    -int maxTurns
    -Player player
    -Opponent opponent
    +GameState(Player, Opponent)
    +int getTurn()
    +void nextTurn()
    +boolean isGameOver()
    +void setTurnWithoutEvents(int)
    +Player getPlayer()
    +Opponent getOpponent()
    +String getGameStatus()
}

Game --> GameEngine
Game --> GameState
GameState --> Player
GameState --> Opponent
GameEngine --> GameState

%% ===== model package =====
class Player {
    -int balance
    -List~Building~ buildings
    -List~String~ logs
    +Player(int)
    +int getBalance()
    +void addBalance(int)
    +void deductBalance(int)
    +List~Building~ getBuildings()
    +boolean buyBuilding(Building)
    +boolean upgradeBuilding(Building)
    +boolean sellBuilding(Building)
    +void addLog(String)
    +void clearLog(String)
    +List~String~ getLogs()
    +void setBalance(int)
    +void restoreBuilding(Building)
    +int collectRent()
    +int payMaintenance()
    +int getNetWorth()
    +String toString()
}

class Opponent {
    -int wealth
    +Opponent(int)
    +int getWealth()
    +void growWealth()
    +void addWealth(int)
    +String toString()
}

Player o-- Building


%% ===== randomevent package =====
class RandomEvent {
    <<interface>>
    +String apply(GameState state)
}
class BonusRentEvent {
    +String apply(GameState state)
}
class EarthquakeEvent {
    +String apply(GameState state)
}
class EmergencyMaintenanceEvent {
    +String apply(GameState state)
}

class KamranBoostEvent {
    +String apply(GameState state)
}
class MarketCrashEvent {
    +String apply(GameState state)
}
class PropertyTaxEvent {
    +String apply(GameState state)
}

RandomEvent <|.. BonusRentEvent
RandomEvent <|.. EarthquakeEvent
RandomEvent <|.. EmergencyMaintenanceEvent
RandomEvent <|.. KamranBoostEvent
RandomEvent <|.. MarketCrashEvent
RandomEvent <|.. PropertyTaxEvent

%% ===== buildings package =====
class Building {
    -String name
    -int cost
    -int baseRent
    -int maintenance
    -boolean upgraded
    +Building(String, int, int, int, double)
    +int getRent()
    +String getName()
    +int getCost()
    +int getMaintenance()
    +boolean isUpgraded()
    +boolean upgrade()
    +String toString()
}

class BuildingFactory {
    +static Building createBuildingByName(String)
}

class BuildingWithIcon {
    -Building building
    -ImageIcon icon
    +BuildingWithIcon(Building, String)
    +Building getBuilding()
    +ImageIcon getIcon()
    +String toString()
}

BuildingWithIcon --> Building
Player --> Building
BuildingFactory --> Building

%% ===== music package =====
class MusicPlayer {
    -Clip clip
    +void playLoop(String path)
    +void stop()
}

%% ===== saveload package =====
class SaveManager {
    +saveGame(GameState, String)
    +loadGame(String)
}
SaveManager --> GameState 
SaveManager --> BuildingFactory

%% ===== ui package =====
class DifficultySelectionScreen {
    -ActionListener difficultyChosenCallback
    +DifficultySelectionScreen(ActionListener)
    +private JButton createStyledButton(String)
    +protected void paintComponent(Graphics)
}

class UI {
    -JFrame frame;
    -JTextArea gameLog;
    +String formatMoney(amount: int): String
    +void showPurchaseAnimation(buildingName: String, icon: ImageIcon)
    +void showTurnAnimation()
    +void showNotification(message: String, color: Color)
    +void showGameOverDialog(winner: String)
    +String getGameStatsSummary(): String
    +Building getSelectedBuilding(): Building
    +Building copyOf(b: Building): Building
}

UI --> GameEngine 
UI --> GameState 
UI --> Player 
UI --> BuildingWithIcon 
UI --> Building 
UI --> RandomEvent
UI --> DifficultySelectionScreen
UI --> MusicPlayer

```


