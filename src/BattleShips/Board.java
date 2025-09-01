package BattleShips;

//𖦏 - Hit Symbol
//⦻ - Miss Symbol

public class Board {
    private final int boardSize = 10;

    //initialising board size for 10x10 grid
    private String[][] Board = new String[10][10];

    //Types of ships will be denoted by a letter in the board
    public void drawBoard(){ //get it to pass in player to also print which players board we're printing
        System.out.println("Printing the Board");
        System.out.println("-".repeat(60));
        for(String[] row: Board){

            for(String cell: row){
                printCell(cell);
            };
            System.out.print("\n");
        }
    }

    private String printCell(String cell) {

        if (cell.equals("") || cell == null) {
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

    private boolean checkShot(int row, int col){
        //checking for a hit and a miss with 𖦏 and ⦻
        if (Board[row][col].equals("\uD81A\uDD8F") || Board[row][col].equals("⦻")){
            System.out.println("A shot has already been fired here, try again!");
            return false;
        }

        return true;
    }
}