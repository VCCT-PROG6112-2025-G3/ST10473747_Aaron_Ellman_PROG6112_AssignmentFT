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

    public Board takeShot(int x, int y, Board opponentBoard){
        if(opponentBoard.checkShot(x, y) && opponentBoard.checkHit(x, y)){

            opponentBoard.getGrid()[x][y] = "\uD81A\uDD8F";
            attackBoard.getGrid()[x][y] = "\uD81A\uDD8F";
            System.out.println("You hit your shot.");
            return opponentBoard;
        }

        opponentBoard.getGrid()[x][y] = "⦻";
        attackBoard.getGrid()[x][y] = "⦻";
        System.out.println("You Missed.");
        return opponentBoard;
    }
}
