/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package tvseriesapplication;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;


public class SeriesTest {
    
    public SeriesTest() {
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
     * Tests of validAgeRestriction method, of class Series.
     */
    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        
        //testing valid ages within the range of 2(exclusive) to 18(inclusive)
        Series instance = new Series();
        boolean expResult = true;
        
        boolean result = instance.validAgeRestriction("18");
        assertEquals(expResult, result);
        
        result = instance.validAgeRestriction("16");
        assertEquals(expResult, result);
        
        result = instance.validAgeRestriction("3");
        assertEquals(expResult, result);
        
    }
    
    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        
        //testing invalid ages outside valid the range of 2(exclusive) to 18(inclusive)
        Series instance = new Series();
        boolean expResult = false;
        
        boolean result = instance.validAgeRestriction("19");
        assertEquals(expResult, result);
        
        result = instance.validAgeRestriction("2");
        assertEquals(expResult, result);
        
        result = instance.validAgeRestriction("-1");
        assertEquals(expResult, result);
        
    }

    /**
     * Tests of findSeries method, of class Series.
     */
    //testing that the method actually finds series
    @Test
    public void TestSearchSeries() {
        
        Series instance = new Series();
        
        instance.CaptureSeries("1", "Test Series 1", "13", "10");
        instance.CaptureSeries("2", "Test Series 2", "13", "10");
        
        String searchID = "1";
        
        boolean result = instance.searchSeries(searchID);
        boolean expResult = true;
        
        assertEquals(expResult, result);
        
    }
    
    //testing when the method doesnt finds series
    @Test
    public void TestSearchSeries_SeriesNotFound() {
        
        Series instance = new Series();
        
        instance.CaptureSeries("1", "Test Series 1", "13", "10");
        instance.CaptureSeries("2", "Test Series 2", "13", "10");
        
        String searchID = "3";
        
        boolean result = instance.searchSeries(searchID);
        boolean expResult = false;
        
        assertEquals(expResult, result);
        
    }
    

    /**
     * Test of updateSeries method, of class Series.
     */
    //testing proper updates testing each part of the update; name, age and num episodes
    @Test
    public void TestUpdateSeries() {
        
        Series instance = new Series();
        instance.CaptureSeries("1", "Old Name", "13", "10");

        instance.updateSeries("1", "New Name", "16", "12");

        SeriesModel updatedSeries = null;
        for (SeriesModel s : instance.getSeriesModels()) { 
            if (s.getSeriesId().equals("1")) {
                updatedSeries = s;
                break;
            }
        }

        
        assertNotNull(updatedSeries);
        assertEquals("New Name", updatedSeries.getSeriesName());
        assertEquals("16", updatedSeries.getSeriesAge());
        assertEquals("12", updatedSeries.getSeriesNumberOfEpisodes());
 
    }

    /**
     * Tests of DeleteSeries method, of class Series.
     */
    /*testing the series gets deleted from the array by checking its length has decreased
    and checking that the remaining series are/is the correct one, ensuring the correct 
    one was deleted
    */
    @Test
    public void TestDeleteSeries() {
        
        Series instance = new Series();
        instance.CaptureSeries("1", "Series One", "13", "10");
        instance.CaptureSeries("2", "Series Two", "16", "12");

        // Expected result: after deleting ID "1", only one series remains, ID "2"
        int expSize = 1;
        String expRemainingId = "2";

        
        instance.DeleteSeries("1", "y");

        
        int resultSize = instance.getSeriesModels().size();
        String resultRemainingId = instance.getSeriesModels().get(0).getSeriesId();

        
        assertEquals(expSize, resultSize);
        assertEquals(expRemainingId, resultRemainingId);
        
    }
    
    //testing the deletion of a series when the wrong id is given
    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        
        Series instance = new Series();
        instance.CaptureSeries("1", "Series One", "13", "10");
        instance.CaptureSeries("2", "Series Two", "16", "12");

        // Act: try deleting a non-existent ID
        instance.DeleteSeries("3", "y");

        // Assert size didn't change
        assertEquals(2, instance.getSeriesModels().size());

        // Assert IDs are still the same
        assertEquals("1", instance.getSeriesModels().get(0).getSeriesId());
        assertEquals("2", instance.getSeriesModels().get(1).getSeriesId());
        
    }
   
}

//==============================================================================
//================================END OF FILE===================================
//==============================================================================
