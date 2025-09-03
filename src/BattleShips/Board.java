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

    private String printCell(String cell) {

        if (cell == null || cell.equals("")) {
            //print empty spot
            System.out.printf("|~|");
            return "Empty";
        }
        else {
            //print occupied spot
            System.out.printf("|%s|", cell);
            return "Occupied";
        }
    }

    public boolean checkShot(int x, int y){
        //checking for a previous hit and a miss with 𖦏 and ⦻
        if (Grid[x][y].equals("\uD81A\uDD8F") || Grid[x][y].equals("⦻")){
            return false;
        }
        return true;
    }

    //only checking for blank because checkShot is used first and checks the other stuff
    public boolean checkHit(int x, int y){
        if(Grid[x][y].equals("")){
            return false;
        }

        return true;
    }

    //putting all the ships randomly in valid positions and returning the board
    public String[][] placeShips(){
        //looping through the board for each ship

        enum Orientation {
            VERTICAL,
            HORIZONTAL
        }

        Orientation[] values = Orientation.values();

        for(Ship ship: ships) {

            boolean canPlace;

            do{
                //Question: How to generate a random number java
                //Answer: "https://www.w3schools.com/java/java_howto_random_number.asp"
                int randomNum = (int)(Math.random() * 2); //generates random number x where 0 <= x < 2
                Orientation randomOrientation = values[randomNum];

                int x = (int) (Math.random() * boardSize);
                int y = (int) (Math.random() * boardSize);

                canPlace = true;
                int step = 0;

                if (randomOrientation == Orientation.HORIZONTAL) {
                    step = (x + (ship.getLength())) <= boardSize - 1 ? 1 : -1;

                    for (int i = 0; i < ship.getLength(); i++) {
                        if (!Grid[x + i * step][y].equals("")) {
                            canPlace = false;
                            break;
                        }
                        ;
                    }

                    if (canPlace) {
                        for (int i = 0; i < ship.getLength(); i++) {
                            Grid[x + i * step][y] = ship.getSymbol();
                        }
                    }
                } else { //vertical
                    step = (y + (ship.getLength())) <= boardSize - 1 ? 1 : -1;

                    for (int i = 0; i < ship.getLength(); i++) {
                        if (!Grid[x][y + i * step].equals("")) {
                            canPlace = false;
                            break;
                        }
                    }

                    if (canPlace) {
                        for (int i = 0; i < ship.getLength(); i++) {
                            Grid[x][y + i * step] = ship.getSymbol();
                        }
                    }
                }

            } while(!canPlace);
        }


        return getGrid();
    }

    //checking for a win
    public boolean allShipsSunk(){
        for(String[] row: getGrid()){
            for(String cell: row){
                if(!(cell.equals("\uD81A\uDD8F") || cell.equals("⦻") || cell.equals(""))){
                    return false;
                }
            }
        }

        return true;
    }
}