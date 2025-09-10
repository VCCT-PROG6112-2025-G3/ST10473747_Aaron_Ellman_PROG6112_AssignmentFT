/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package BattleShips;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.HashMap;

/**
 *
 * @author aaron
 */
public class BoardTest {
    
    public BoardTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of processShot method, of class Board.
     */
    @Test
    public void testProcessShot() {
        System.out.println("processShot");
        Board testBoard = new Board();
        
        String[][] grid = testBoard.getGrid();

        //manually placing ships for testing purposes
        grid[0][2] = "C";

        //manually cells as already shot
        grid[3][7] = "X";
        grid[3][8] = "0";
        
        
        assertEquals("hit", testBoard.processShot(0,2));
        assertEquals("miss", testBoard.processShot(1,2));
        assertEquals("invalid", testBoard.processShot(3,7));
        assertEquals("invalid", testBoard.processShot(3,7));
    }

    /**
     * Test of placeShips method, of class Board.
     */
    @Test
    public void testPlaceShips() {
        
        Board testBoard = new Board();
        
        testBoard.placeShips();
        
        //Asked Chatgpt: How to store the ships symbol and respecitve count
        //*Answer*
        HashMap<String, Integer> shipcellCounts = new HashMap<>();
        shipcellCounts.put("C", 0); 
        shipcellCounts.put("A", 0);
        shipcellCounts.put("S", 0); 
        shipcellCounts.put("D", 0); 
        shipcellCounts.put("B", 0); 
        
        //Asked Chatgpt: How to change values in a HashMap java
        //Answer: map.put("apple", map.get("apple") + 1);
        for(String[] row: testBoard.getGrid()){
            for(String cell: row){
                if(!cell.equals("")){
                    System.out.println(cell);
                    shipcellCounts.put(cell, shipcellCounts.get(cell) + 1);
                }
                
            }
        }
        
        
        /*creating array of Ships including each type of ship, looping through each ship and testing
        to see whether the length of the ship is equal to the number of its symbol on the board 
        */
   
        Ship[] ships = {new Carrier(), new Cruiser(), new Destroyer(), new Submarine(), new BattleShip()};
        
        for(Ship ship: ships){
            int expresult = ship.getLength();
            int result = shipcellCounts.get(ship.getSymbol());
            
            
            assertEquals(expresult, result);
        }
        
        
    }

    /**
     * Test of allShipsSunk method, of class Board.
     */
    //testing all cases here
    @Test
    public void testAllShipsSunk() {
        System.out.println("allShipsSunk");
        Board testBoard = new Board();
        
        //checking an empty grid
        boolean expResult = true;
        boolean result = testBoard.allShipsSunk();
        assertEquals(expResult, result);
        
        
        //testing with a ship
        String[][] Grid = testBoard.getGrid();
        Grid[0][2] = "C";
        expResult = false;
        result = testBoard.allShipsSunk();
        assertEquals(expResult, result);
        
        //testing with a hit
        Grid[0][2] = "X";
        expResult = true;
        result = testBoard.allShipsSunk();
        assertEquals(expResult, result);
        
        //testing with a miss
        Grid[0][2] = "O";
        expResult = true;
        result = testBoard.allShipsSunk();
        assertEquals(expResult, result);
     
    }
    
}

//==============================================================================
//================================END OF FILE===================================
//==============================================================================
