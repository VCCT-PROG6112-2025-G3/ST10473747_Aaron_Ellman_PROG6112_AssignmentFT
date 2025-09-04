# SECTION A:
# Question 1

## Overview - TV Series Application - 2025
The **TV Series Application** is a simple Java console application that allows users to manage a collection of TV series. Users can add, search, update, and delete series, as well as generate a report of all series in the system. This project demonstrates the use of **Java classes, ArrayLists, methods, input validation, and basic console interaction**.


## Features
- **Add a New Series**  
  Capture the details of a series including:  
  - Series ID  
  - Series Name  
  - Age Restriction (validated between 3 and 18)  
  - Number of Episodes  

- **Search for a Series**  
  Search by Series ID and display all details if found.  

- **Update Series Details**  
  Update the name, age restriction, and number of episodes for an existing series.  

- **Delete a Series**  
  Delete a series from the system using its ID (with confirmation).  

- **Generate Series Report**  
  Print all series stored in the system in a clear, formatted report.  

## Classes
1. **TVSeriesApplication.java**  
   - The main class that runs the application and presents a console menu for the user.  
   
2. **Series.java**  
   - Manages all series operations such as adding, searching, updating, deleting, and reporting.  
   - Stores series data in an `ArrayList` of `SeriesModel` objects.  

3. **SeriesModel.java**  
   - Represents a single TV series with properties: ID, name, age restriction, and number of episodes.  

### Requirements

- Java 21 or higher
- A console or terminal for running the program

## Running the project

1. Clone the repository:

```bash
git clone https://github.com/aaronellmanVC/Practical-Assignment-1.git
```
2. Open the project folder and run the `TVSeriesApplication.java` class in your preferred Java IDE (e.g., NetBeans, IntelliJ, Eclipse). 

## Testing
The project includes **JUnit tests** for:  
- Valid and invalid age restrictions  
- Searching series (found and not found)  
- Updating series details  
- Deleting series (successful and ID not found)   


## Notes
- This is a console-based application, suitable for learning Java OOP, ArrayLists, and input validation.  
- Future improvements could include:  
  - Saving series to a file or database  
  - Adding GUI support with JavaFX or Swing  
  - Improving input validation with regex

---

# SECTION B:
# Question 1

## Overview - Battleships Game

A simple console-based implementation of the classic **Battleships** game in Java.  
This project allows a player to play against a CPU, taking turns to attack each other's ships until all ships of one side are sunk.

### Features

- Singleplayer mode: Player vs CPU
- Randomized ship placement for the CPU
- Hit and miss tracking on both attack and defense boards
- Console-based interface
- Input validation (prevents shooting at the same spot twice)
- Game board visualization

### How to Play

1. Run the `BattleShipsGame` class.
2. Enter the coordinates for your shots in the format `A5`, `B3`, etc.
3. The CPU will take its turn automatically.
4. The game continues until all ships of one side are sunk.
5. The game prints messages for hits, misses, and repeated shots.
6. You may need to scroll up after a turn due to the way it is printed.


## Ship Types and Symbols

| Ship Type      | Symbol |
|----------------|--------|
| Carrier        | C      |
| Battleship     | B      |
| Cruiser        | R      |
| Submarine      | S      |
| Destroyer      | D      |

### Other Symbols

| Symbol | Meaning       |
|--------|---------------|
| X     | Hit           |
| O     | Miss          |
| ~      | Empty water   |

### Requirements

- Java 21 or higher
- A console or terminal for running the program

### Running the Game

1. Clone the repository:

```bash
git clone https://github.com/aaronellmanVC/Practical-Assignment-1.git
```
2. Open the project folder and run the `BattleShipsGame.java` class in your preferred Java IDE (e.g., NetBeans, IntelliJ, Eclipse).
