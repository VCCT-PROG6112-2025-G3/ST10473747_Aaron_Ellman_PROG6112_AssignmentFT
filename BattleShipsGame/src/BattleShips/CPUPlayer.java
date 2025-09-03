package BattleShips;

public class CPUPlayer extends Player {
    private Board CPUBoard;
    private boolean[][] shotsTried;

    public CPUPlayer(){
        this.CPUBoard = new Board();
        CPUBoard.placeShips();
    }

    public int[] chooseShot(Board playerBoard){
        int x,y;
        int[] coords;

        do{

            x = (int)(Math.random() * CPUBoard.getBoardSize());
            y = (int)(Math.random() * CPUBoard.getBoardSize());

            coords = new int[]{x,y};

        }while(!playerBoard.checkShot(x,y));

        return coords;
    }


    public Board takeShot(Board playerBoard){
        int[] coords = chooseShot(playerBoard);

        return super.takeShot(coords[0], coords[1], playerBoard, true);
    }


}
