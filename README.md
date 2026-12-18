# Boggle Game

A Java implementation of Boggle that generates letter boards and searches for valid dictionary words using recursive backtracking.

## Overview

BoggleGame is a command-line Java application that finds words on a two-dimensional letter board. Words are formed by connecting adjacent tiles horizontally, vertically, or diagonally. Each tile can only be used once within a word, while the same tile can participate in multiple different words.

The project implements board generation, dictionary validation, word searching, and path verification.

## Features

- **Random Board Generation:** Creates randomized Boggle boards for a specified dimension.
- **Word Discovery:** Searches a board for valid dictionary words containing at least three letters.
- **Length-Based Search:** Counts words or finds a word matching a specified length.
- **Dictionary Validation:** Checks whether a candidate word exists in the dictionary.
- **Board Validation:** Determines whether a word can be constructed from adjacent board tiles.
- **Path Tracking:** Returns the sequence of tiles used to form a word.
- **Tile Verification:** Validates that a sequence of tiles follows Boggle's adjacency and letter-order rules.

## Algorithms and Implementation

### Recursive Backtracking

The core word-search functionality uses recursive backtracking to explore possible paths through the board.

Starting from each tile, the algorithm explores neighboring positions to build candidate words. It tracks visited tiles to prevent reusing a tile within the same word. When a path cannot produce a valid word, the algorithm backtracks to the previous tile and explores another direction.

### Dictionary Pruning

Dictionary lookups are used to eliminate search paths that cannot lead to valid words. Checking whether a candidate sequence is a dictionary prefix allows the search to stop exploring paths that cannot form a valid word.

This reduces unnecessary exploration compared with checking every possible sequence of adjacent tiles.

### Board Traversal

The board is represented as a two-dimensional character array. Neighboring positions include horizontal, vertical, and diagonal tiles. Search operations traverse the board while maintaining the current word and visited-tile state.

## Project Structure

| File | Description |
|---|---|
| `BoggleGame.java` | Implements board generation, searching, validation, and word discovery. |
| `BoggleGameInterface.java` | Defines the Boggle game operations. |
| `Tile.java` | Represents a position on the Boggle board. |
| `DictInterface.java` | Defines the dictionary operations used during searches. |
| `MyDictionary.java` | Provides the dictionary implementation. |
| `Main.java` | Provides a driver for running and testing the application. |
| `dict8.txt` | Example word dictionary. |

## Running the Project

The project uses standard Java and can be compiled from the command line.

```bash
javac *.java
java Main
```

The application uses `dict8.txt` as its example dictionary.

## Technologies

- **Language:** Java
- **Algorithms:** Recursive backtracking, depth-first search, and pruning
- **Data Structures:** Two-dimensional arrays, lists, and dictionary-based word lookup

## Key Concepts

This project demonstrates recursive problem solving, exhaustive search optimization, graph-style traversal, and dictionary-based prefix validation. It applies these concepts to a constrained word-search problem where each candidate solution must satisfy both adjacency and tile-reuse rules.
