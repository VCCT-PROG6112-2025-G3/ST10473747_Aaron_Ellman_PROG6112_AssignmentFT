/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tvseriesapplication;

/**
 *
 * @author aaron
 */

//Check with lecturer about these all being strings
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
    
    public String getSeriesId() {
        return SeriesId;
    }
    
    public String getSeriesName() {
        return SeriesName;
    }
    
    public void setSeriesName(String newName) {
        SeriesName = newName;
    }

    public String getSeriesAge() {
        return SeriesAge;
    }
    
    public void setSeriesAge(String newAge) {
        SeriesAge = newAge;
    }

    public String getSeriesNumberOfEpisodes() {
        return SeriesNumberOfEpisodes;
    }
    
    public void setSeriesNumberOfEpisodes(String newnumEpisodes) {
        SeriesNumberOfEpisodes = newnumEpisodes;
    }
       
}
