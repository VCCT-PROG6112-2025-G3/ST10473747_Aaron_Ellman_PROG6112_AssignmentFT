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

/**
 *
 * @author aaron
 */
public class PlayerTest {
    
    public PlayerTest() {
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
     * Tests of takeShot method, of class Player.
     */
    //testing taking a shot that hits
    @Test
    public void testTakeShotHit() {
        System.out.println("takeShot");
        
        int x = 2;
        int y = 3;
        Player player = new Player();
        CPUPlayer cpu = new CPUPlayer();
        Board opponentBoard = cpu.getOwnBoard();
        opponentBoard.getGrid()[2][3] = "C";
        
        opponentBoard.drawBoard();
        
        player.takeShot(x, y, opponentBoard, false);
        assertEquals("X", opponentBoard.getGrid()[2][3]);
    }
    
    //testing taking a shot that misses
    /*NOTE: Cannot test for invalid because that case is offloaded to processShot which is also 
    tested in BoardTest.java
    */
    @Test
    public void testTakeShotMiss() {
        System.out.println("takeShot");
        
        //x and y are wrong so that it misses
        int x = 1;
        int y = 3;
        Player player = new Player();
        CPUPlayer cpu = new CPUPlayer();
        Board opponentBoard = cpu.getOwnBoard();
        opponentBoard.getGrid()[2][3] = "C";
        
        opponentBoard.drawBoard();
        
        player.takeShot(x, y, opponentBoard, false);
        assertEquals("O", player.getAttackBoard().getGrid()[x][y]);
    }
    
    
    
}

//==============================================================================
//================================END OF FILE===================================
//==============================================================================
