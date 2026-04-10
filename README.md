# Java Minesweeper

A retro-styled desktop implementation of the classic Minesweeper game built using **Java Swing**. This project features a 9x9 grid, recursive reveal logic, and custom color-coded indicators for an authentic gameplay experience.

## 🎮 Features

* **Classic Gameplay**: 10 hidden mines placed randomly on a 9x9 board.
* **Recursive Reveal (Flood Fill)**: Clicking an empty cell (0 adjacent mines) triggers a chain reaction to automatically clear neighboring safe cells.
* **Visual Feedback**:
    * **Color-Coded Numbers**: Each number (1-8) has a unique color to help players quickly identify mine proximity.
    * **Custom Icons**: Utilizes the `Segoe UI Symbol` font for the "✘" mine icon.
* **Game Over Logic**: Instant reveal of all mine locations upon hitting a bomb, followed by a status notification.

## 📂 Project Structure

The source code is organized into the following components within the `minesweeper` package:

| File | Role |
| :--- | :--- |
| **MineSweeper.java** | The main entry point that launches the game application. |
| **MSGUI.java** | **View/Model**: Handles the 9x9 grid initialization, random mine placement, and adjacency calculations. |
| **BtnHandler.java** | **Controller**: Manages action listeners, recursive reveal logic, and "Game Over" states. |

## 🕹️ Controls

* **Left Click**: Reveal a cell.
* **Numbers**: Indicate how many mines are in the 8 surrounding squares.
* **Empty Cells**: Automatically clear surrounding safe areas to speed up gameplay.

## 🛠️ Installation & Usage

1.  **Compile the source**:
    ```bash
    javac minesweeper/*.java
    ```
2.  **Run the application**:
    ```bash
    java minesweeper.MineSweeper
    ```

## 📝 Technical Implementation Details
* **Algorithm**: Uses a recursive search in the `revealNeighbours` method to handle empty cell expansion.
* **UI Management**: Employs `GridLayout(9,9)` for a perfectly symmetrical game board and `JOptionPane` for end-game notifications.
* **Resourcefulness**: Developed with a focus on efficient logic suitable for standard hardware environments.
