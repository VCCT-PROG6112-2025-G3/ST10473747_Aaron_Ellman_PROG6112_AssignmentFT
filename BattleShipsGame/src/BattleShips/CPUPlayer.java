package BattleShips;

//child class of Player
public class CPUPlayer extends Player {
    private Board CPUBoard;
    private boolean[][] shotsTried;
    
    
    //constructor for cpuplayer that creates a new booard and places ships on it
    public CPUPlayer(){
        this.CPUBoard = new Board();
        CPUBoard.placeShips();
    }
    
    public int[] chooseShot(Board playerBoard){
        int x,y;
        int[] coords;
        
        String result;
        /*choosing shots repeatedly until one is valid and processing the shot and 
        returning the coords of the shot*/
        do{
            //the reference for this is in board in placeships
            x = (int)(Math.random() * CPUBoard.getBoardSize());
            y = (int)(Math.random() * CPUBoard.getBoardSize());
            
            
            result = playerBoard.processShot(x, y);

            coords = new int[]{x,y};

        }while(result.equals("invalid"));

        return coords;
    }

    //using the parent class's takeshot method to actually fire the shot and change the board
    public Board takeShot(Board playerBoard){
        int[] coords = chooseShot(playerBoard);

        return super.takeShot(coords[0], coords[1], playerBoard, true);
    }


}

//==============================================================================
//================================END OF FILE===================================
//==============================================================================
