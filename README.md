# The Little Dragon's First Flight

## Project Overview

The Little Dragon's First Flight is a text-based adventure
game developed using Java and Eclipse.

The player controls a young dragon named Ember who must
collect the Moonseed and light the Village Beacon before
sunset.

Ember has 75 minutes to complete the adventure and can
carry up to three backpack slots of equipment.

## Game Locations

- Camp
- River Gorge
- Cloud Ridge
- Whispering Forest
- Village Beacon

## Game Features

- Single-player and multiplayer gameplay
- Random challenges and riddles
- Backpack and equipment management
- Bonus items and resupply stops
- Time management and scoring
- Multiple game endings
- Save and load functionality
- Automatic game saving
- Player history and leaderboard

## Java Concepts Used

- Inheritance and abstraction
- Interfaces and method overriding
- Method overloading
- Enumerations and inner classes
- Singleton and immutable objects
- Exception handling
- Collections and sorting
- Comparable and Comparator
- Functional interfaces and lambda expressions
- ResourceBundle and localization
- JDBC and Apache Derby
- Serialization and deserialization
- Java NIO
- Multithreading and ExecutorService
- Log4j2 logging

## Development Environment

- Java 21
- Eclipse IDE
- Apache Derby 10.17.1.0
- Apache Log4j 2.17.2
- Git and GitHub

## Required Libraries

The following libraries are used in the project.

- log4j-api-2.17.2.jar
- log4j-core-2.17.2.jar
- derby-10.17.1.0.jar
- derbyshared-10.17.1.0.jar

## How to Run

1. Import the project into Eclipse.
2. Configure JDK 21.
3. Add the required JAR files to the resources folder.
4. Verify the libraries under Java Build Path.
5. Open the adventure package.
6. Right-click AdventureDemo.java.
7. Select Run As > Java Application.
8. Follow the instructions in the console.

## Database

Apache Derby stores completed game results and player
history. The database and required table are created
automatically when the application starts.

## Saving and Loading

Players can save their progress by entering a full file
path. Saved games can be restored through the Load Game
option in the main menu.

## Concurrency Implementation

I used ExecutorService to automatically save game
progress in the background after completing each path.

This allows the player to continue playing while the
save file is being written.

A copy of the game progress is created before starting
the background task to prevent changes during saving.

## Author

Dean Martin

This project was completed individually.