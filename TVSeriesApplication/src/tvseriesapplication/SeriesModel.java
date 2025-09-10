/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tvseriesapplication;

/**
 *
 * @author aaron
 */

//class with attributes for each property of the series, getters and setters
public class SeriesModel {
    
    public String SeriesId;
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfEpisodes;

    public SeriesModel(String SeriesId, String SeriesName, String SeriesAge, String SeriesNumberOfEpisodes){
    
        this.SeriesId = SeriesId;
        this.SeriesName = SeriesName;
        this.SeriesAge = SeriesAge;
        this.SeriesNumberOfEpisodes = SeriesNumberOfEpisodes;
        
    }
    
    //accessor methods(getters)
    public String getSeriesId() {
        return SeriesId;
    }
    
    public String getSeriesName() {
        return SeriesName;
    }
    
    public String getSeriesAge() {
        return SeriesAge;
    }
    
    public String getSeriesNumberOfEpisodes() {
        return SeriesNumberOfEpisodes;
    }
    
    //mutator methods(setters)
    public void setSeriesName(String newName) {
        SeriesName = newName;
    }
    
    public void setSeriesAge(String newAge) {
        SeriesAge = newAge;
    }
    
    public void setSeriesNumberOfEpisodes(String newnumEpisodes) {
        SeriesNumberOfEpisodes = newnumEpisodes;
    }
       
}

//==============================================================================
//================================END OF FILE===================================
//==============================================================================