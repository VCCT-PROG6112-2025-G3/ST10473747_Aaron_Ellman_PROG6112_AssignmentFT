package BattleShips;
import java.util.Scanner;

//enum for whose turn it is
public class BattleShipsGame {
    enum Turn{
        PLAYER,
        CPU
    }
    
    //main method for the main game loop
    public static void main(String[] args) {
        
        //instantiating player and cpuplayer objects
        Player player = new Player();
        CPUPlayer cpu = new CPUPlayer();
        
        //instantiating scanner object
        Scanner playerInput = new Scanner(System.in);
        
        //setting the players turn
        Turn currentTurn = Turn.PLAYER;

        while (!(player.getOwnBoard().allShipsSunk() || cpu.getOwnBoard().allShipsSunk())){
            wait(1000);
            System.out.println("Defence Grid: ");
            player.getOwnBoard().drawBoard();
            wait(1000);
            System.out.println("Attack Grid: ");
            player.getAttackBoard().drawBoard();
            wait(1000);
            
            //executing based on whether it is the players' turn or cpu's turn
            if (currentTurn == Turn.PLAYER) {

                boolean canShoot = false;

                while (!canShoot) {
                    wait(1000);
                    System.out.println("Enter spot to fire at(A-J,1-10 e.g.A5)!");
                    
                    //parsing and setting coordinates
                    int[] coords = parseCoords(playerInput.nextLine());
                    int x = coords[0];
                    int y = coords[1];
                    
                    //if the coordinates are invalid go to next iteration of loop
                    if(!validCoords(x, y, player.getOwnBoard())){
                        System.out.println("Coordinates out of bounds, Try Again!");
                        continue;
                    }
                    
                    wait(1000);
                    String result = cpu.getOwnBoard().processShot(x, y); //checking the result of the shot
                    
                    //checking gor an invalid shot, if invalid the loop goes to next iteration
                    if(result.equals("invalid")) {
                        System.out.println("A shot has already been placed here, try again!");
                    } else {
                        player.takeShot(x, y, cpu.getOwnBoard(), false);
                        canShoot = true;
                    }

                }

                currentTurn = Turn.CPU; //switching turn to cpu
            }
            else{
                
                //cpu firing a shot with takeshot and switching turn to players' turn after
                wait(1000);
                System.out.println("CPU's turn to fire!");
                wait(1000);
                cpu.takeShot(player.getOwnBoard()); 

                currentTurn = Turn.PLAYER; 
            }

        }
    }
    
    //taking in a string the user has inputted for coordinates and returning coordinates in an array
    public static int[] parseCoords(String input){
        //removing extra whitespace and ensuring all letters are uppercase
        input = input.trim().toUpperCase();

        char rowChar = input.charAt(0);
        int row = rowChar - 'A';

        // -1 because the user can enter up to the actual size of board but indexing starts at 0
        int col = Integer.parseInt(input.substring(1)) - 1;

        return new int[]{row,col};
    }
    
    //checks for valid integer that is between 0 (inclusive) and 10 (exclusive) for both x and y 
    public static boolean validCoords(int x, int y, Board board){
        if(x < board.getBoardSize() && x >= 0 && y < board.getBoardSize() && y >= 0){
            return true;
        }

        return false;
    }
    //Asked Chatgpt how to make a method that can make a delay in the main loop
    //*Answer*
    public static void wait(int ms){
        try{
            Thread.sleep(ms);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}

//==============================================================================
//================================END OF FILE===================================
//==============================================================================
