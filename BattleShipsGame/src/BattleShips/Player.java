package BattleShips;

public class Player {
    //attributes for the attacking board and the one with the player's ships
    private Board ownBoard;
    private Board attackBoard;
    
    
    //constructor to create a new board for the player, place the ships and create the attack board
    public Player(){
        this.ownBoard = new Board();
        ownBoard.placeShips();

        this.attackBoard = new Board();
    }
    
    /*getters that return the board that contains the players ships and
    the board that shows their attack history*/
    public Board getOwnBoard(){
        return ownBoard;
    }

    public Board getAttackBoard(){
        return attackBoard;
    }

    //method to fire the shot given coordinates, and the board to alter
    public Board takeShot(int x, int y, Board opponentBoard, boolean isCPU){
        //validating the shot first
        String result = opponentBoard.processShot(x, y);
        
        //if the shot was valid, and hit we change the board and print a message
        if(result.equals("hit")){
            
            opponentBoard.getGrid()[x][y] = "X";
            attackBoard.getGrid()[x][y] = "X";
            if (isCPU){
                System.out.println("You got hit!");
            }else{
                System.out.println("You hit your shot!");
            }
        }
            //if it missed, the boards will be changed and a message will be printed to tell the user
        else if(result.equals("miss")){
            
            opponentBoard.getGrid()[x][y] = "O";
            attackBoard.getGrid()[x][y] = "O";
            if(isCPU) {
                System.out.println("You didn't get hit!");
            }else{
                System.out.println("You missed!");
            }
            
        }
        
        return opponentBoard;
    }
}

//==============================================================================
//================================END OF FILE===================================
//==============================================================================
