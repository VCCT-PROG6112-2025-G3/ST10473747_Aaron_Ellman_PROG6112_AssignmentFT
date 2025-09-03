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
        if(opponentBoard.checkShot(x, y) && opponentBoard.checkHit(x, y)){

            opponentBoard.getGrid()[x][y] = "\uD81A\uDD8F";
            attackBoard.getGrid()[x][y] = "\uD81A\uDD8F";
            if (isCPU){
                System.out.println("You got hit!");
            }
            return opponentBoard;
        }

        opponentBoard.getGrid()[x][y] = "⦻";
        attackBoard.getGrid()[x][y] = "⦻";
        if(isCPU) {
            System.out.println("You didn't get hit!");
        }
        return opponentBoard;
    }
}
