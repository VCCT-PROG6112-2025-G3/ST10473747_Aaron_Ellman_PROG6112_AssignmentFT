package BattleShips;

public class Board {
    private final int boardSize = 10;

    //initialising board size for 10x10 grid
    private String[][] Grid = new String[10][10];
    private Ship[] ships = {new Carrier(), new Cruiser(), new Destroyer(), new Submarine(), new BattleShip()};

    public String[][] getGrid() {
        return Grid;
    }

    public int getBoardSize(){
        return boardSize;
    }

    //initialising grid to prevent nullpointerexceptions
    public Board() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                Grid[i][j] = "";
            }
        }
    }

    //Types of ships will be denoted by a letter in the board
    public void drawBoard(){ //get it to pass in player to also print which players board we're printing
        System.out.println("-".repeat(60));
        for(String[] row: Grid){

            for(String cell: row){
                printCell(cell);
            };
            System.out.print("\n");
        }
    }

    //taking a variable of type string as input to print it
    private void printCell(String cell) {

        if (cell == null || cell.equals("")) {
            //print empty spot
            System.out.printf("|~|");
        }
        else {
            //print occupied spot
            System.out.printf("|%s|", cell);
        }
    }
    
    //processing the shot, whether it hit, missed or on a previous shot
    public String processShot(int x, int y) {
        // Already shot here
        if (Grid[x][y].equals("X") || Grid[x][y].equals("O")) {
            return "invalid";
        }

        // Ship present = hit
        if (!Grid[x][y].equals("")) { // assuming empty string means no ship
            return "hit";
        }

        // Otherwise = miss
        return "miss";
    
    }
    //Asked ChatGPT for help with writing a method that places items randomly in valid positions
    //*Answer*
    //putting all the ships randomly in valid positions and returning the board
    public String[][] placeShips(){
        //looping through the board for each ship

        //Question: How to create an enum java
        //Answer: "https://www.w3schools.com/java/java_enums.asp"
        enum Orientation {
            VERTICAL,
            HORIZONTAL
        }
        
        //getting the orientation values
        Orientation[] values = Orientation.values();

        for(Ship ship: ships) {

            boolean canPlace;
            
            // Keep trying until the ship is placed successfully
            do{
                //Question: How to generate a random number java
                //Answer: "https://www.w3schools.com/java/java_howto_random_number.asp"
                int randomNum = (int)(Math.random() * 2); //generates random number x where 0 <= x < 2
                Orientation randomOrientation = values[randomNum];
                
                // Generate a random orientation (vertical or horizontal)
                int x = (int) (Math.random() * boardSize);
                int y = (int) (Math.random() * boardSize);

                canPlace = true;
                int step = 0;

                // Handle horizontal placement
                if (randomOrientation == Orientation.HORIZONTAL) {
                    // Decide placement direction depending on whether the ship fits
                    step = (x + (ship.getLength())) <= boardSize - 1 ? 1 : -1;
                    
                    // Check if the space is free for the whole ship
                    for (int i = 0; i < ship.getLength(); i++) {
                        if (!Grid[x + i * step][y].equals("")) {
                            canPlace = false;
                            break;
                        }
                        ;
                    }
                    
                    // if valid place the ship on the grid
                    if (canPlace) {
                        for (int i = 0; i < ship.getLength(); i++) {
                            Grid[x + i * step][y] = ship.getSymbol();
                        }
                    }
                } else { //vertical
                    // Decide placement direction depending on whether the ship fits
                    step = (y + (ship.getLength())) <= boardSize - 1 ? 1 : -1;

                    // Check if the space is free for the whole ship
                    for (int i = 0; i < ship.getLength(); i++) {
                        if (!Grid[x][y + i * step].equals("")) {
                            canPlace = false;
                            break;
                        }
                    }
                    
                    // If valid, place the ship on the grid
                    if (canPlace) {
                        for (int i = 0; i < ship.getLength(); i++) {
                            Grid[x][y + i * step] = ship.getSymbol();
                        }
                    }
                }

            } while(!canPlace);
        }

        // return the updated board after placing all ships
        return getGrid();
    }

    //checking for a win
    public boolean allShipsSunk(){
        //looping through each row in the board
        for(String[] row: getGrid()){
            for(String cell: row){
                //if it isnt an X, an O, or blank then it is a ship
                if(!(cell.equals("X") || cell.equals("O") || cell.equals(""))){
                    return false;
                }
            }
        }
        
        return true;
    }
}

//==============================================================================
//================================END OF FILE===================================
//==============================================================================