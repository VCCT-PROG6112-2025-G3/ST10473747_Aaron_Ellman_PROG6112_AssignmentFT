package BattleShips;
import java.util.Scanner;

public class BattleShipsGame {
    enum Turn{
        PLAYER,
        CPU
    }

    public static void main(String[] args) {
        Player player = new Player();
        CPUPlayer cpu = new CPUPlayer();

        Scanner playerInput = new Scanner(System.in);

        Turn currentTurn = Turn.PLAYER;

        while (!(player.getOwnBoard().allShipsSunk() || cpu.getOwnBoard().allShipsSunk())){
            wait(1000);
            System.out.println("Defence Grid: ");
            player.getOwnBoard().drawBoard();
            wait(1000);
            System.out.println("Attack Grid: ");
            player.getAttackBoard().drawBoard();
            wait(1000);
            if (currentTurn == Turn.PLAYER) {

                boolean canShoot = false;

                while (!canShoot) {
                    wait(750);
                    System.out.println("Enter spot to fire at(e.g. A5)!");

                    int[] coords = parseCoords(playerInput.nextLine());
                    int x = coords[0];
                    int y = coords[1];

                    if (cpu.getOwnBoard().checkShot(x, y) && validCoords(x, y, cpu.getOwnBoard())) {
                        player.takeShot(x, y, cpu.getOwnBoard(), false);
                        wait(750);
                        if (cpu.getOwnBoard().checkHit(x, y)) {
                            System.out.println("Your shot hit one of the enemy's ships!");
                        } else {
                            System.out.println("You missed your shot!");
                        }
                        canShoot = true;
                    }
                    else{
                        wait(750);
                        System.out.println("A shot has already been placed here, try again!");
                    }

                }

                currentTurn = Turn.CPU;
            }
            else{
                wait(750);
                System.out.println("CPU's turn to fire!");
                wait(750);
                cpu.takeShot(player.getOwnBoard());

                currentTurn = Turn.PLAYER;
            }

        }
    }

    public static int[] parseCoords(String input){
        //removing extra whitespace and ensuring all letters are uppercase
        input = input.trim().toUpperCase();

        char rowChar = input.charAt(0);
        int row = rowChar - 'A';

        // -1 because the user can enter up to the actual size of board but indexing starts at 0
        int col = Character.getNumericValue((input.charAt(1)) - 1);

        return new int[]{row,col};
    }

    public static boolean validCoords(int x, int y, Board board){
        if(x < board.getBoardSize() && x >= 0 && y < board.getBoardSize() && y >= 0){
            return true;
        }

        return false;
    }

    //used to slow pace of game to understand what is happening
    public static void wait(int ms){
        try{
            Thread.sleep(ms);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
