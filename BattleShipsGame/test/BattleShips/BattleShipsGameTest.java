
package BattleShips;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

public class BattleShipsGameTest {
    
    public BattleShipsGameTest() {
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
     * Test of parseCoords method, of class BattleShipsGame.
     */
    //Question: Asked chatgpt How to test that 2 arrays are equal
    //Asnswer: *Section Below*
    @Test
    public void testParseCoords() {
        System.out.println("parseCoords");
        String input = "A1";
        int[] expResult = {0,0};
        int[] result = BattleShipsGame.parseCoords(input);
        assertArrayEquals(expResult, result);
        
        input = "B3";
        expResult = new int[]{2,3}; 

    }

    /**
     * Test of validCoords method, of class BattleShipsGame.
     */
    @Test
    public void testValidCoords() {
        System.out.println("validCoords");
        
        Board testBoard = new Board();
        int x = 0;
        int y = 9;
        boolean expResult = true;
        boolean result = BattleShipsGame.validCoords(x, y, testBoard);
        assertEquals(expResult, result);
        
    }
    
}

//==============================================================================
//================================END OF FILE===================================
//==============================================================================
