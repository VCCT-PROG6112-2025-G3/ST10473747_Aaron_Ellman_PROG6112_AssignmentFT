package BattleShips;

public class Player {

    private Board ownBoard;
    private Board attackBoard;

    public Player(){
        this.ownBoard = new Board();
        ownBoard.placeShips();

        this.attackBoard = new Board();
    }

    public Board getOwnBoard(){
        return ownBoard;
    }

    public Board getAttackBoard(){
        return attackBoard;
    }

    public Board takeShot(int x, int y, Board opponentBoard, boolean isCPU){
        String result = opponentBoard.processShot(x, y);
        if(result.equals("hit")){

            opponentBoard.getGrid()[x][y] = "X";
            attackBoard.getGrid()[x][y] = "X";
            if (isCPU){
                System.out.println("You got hit!");
            }else{
                System.out.println("You hit your shot!");
            }
        }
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
