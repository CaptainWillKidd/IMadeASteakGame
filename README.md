# I Made a Steak

## Overview

This is a text-based adventure game written in Java. The player is a chef searching for the perfect steak by exploring a dark cave and an enchanted forest. The game uses classes, methods, conditionals, loops, a Java collection, and a Java interface to demonstrate Java programming concepts.

## Purpose

The purpose of this project is to demonstrate my understanding of Java fundamentals by building an original game in English. I implemented variables, expressions, conditionals, loops, functions, classes, a collection from the Java Collection Framework, and an interface with the `implements` keyword.

## Features

- Interactive text adventure with multiple choices
- Player health, score, and inventory tracking
- `ArrayList<String>` inventory to store items
- `Player` class for player state
- `Enemy` class implementing the `GameAction` interface
- Save final game results to a file named `game_results.txt`

## Requirements Covered

- Variables: `health`, `score`, inventory items, and player name
- Expressions: score and health calculations
- Conditionals: `if`, `else if`, and `else` choices
- Loops: `while` loop for the game flow and input validation
- Functions: multiple methods such as `playGame()`, `exploreCave()`, and `saveGameResult()`
- Classes: `TextAdventureGame`, `Player`, `Enemy`
- Java Collection Framework: `ArrayList` used in `Player` inventory
- Additional requirement: interface with `GameAction` and file writing with `Files.writeString()`

## How to Run

### From VS Code

1. Open the project folder in VS Code.
2. Compile the Java files:
   ```bash
   javac *.java
   ```
3. Run the game:
   ```bash
   java TextAdventureGame
   ```

> Make sure the Java JDK is installed and `javac` / `java` are available in your system `PATH`.

## Development Environment

- Visual Studio Code
- Java JDK (Java Development Kit)
- Windows operating system

# Useful Websites

[CodingZap](https://codingzap.com/text-based-adventure-game-java/)

## Demo Video

[Software Demo Video](http://youtube.link.goes.here)

## Future Work

- Add more adventure scenes and branch choices
- Create a more detailed combat system
- Improve the save and load system for player progress
