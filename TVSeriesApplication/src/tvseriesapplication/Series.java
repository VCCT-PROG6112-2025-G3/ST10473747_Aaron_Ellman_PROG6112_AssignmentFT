package tvseriesapplication;

import java.util.ArrayList;

public class Series {

    private ArrayList<SeriesModel> seriesModels;
    
    public ArrayList<SeriesModel> getSeriesModels() {
        return seriesModels;
    }
    
    public Series(){
        this.seriesModels = new ArrayList<>();
    }
    
    public void CaptureSeries(String seriesID, String seriesName, String seriesAge, String numEpisodes){
        
        //continuously prompting user to input valid age restriction until valid
        //TODO: use regex to check the input contains only numbers
        /*while (!validAgeRestriction(seriesAge)){
            System.out.println("You have entered an invalid Series Age!!! "); 
            System.out.println("Please re-enter a valid series age>> ");
        }*/
        
        SeriesModel newSeries = new SeriesModel(seriesID, seriesName, seriesAge, numEpisodes);
        seriesModels.add(newSeries);
        System.out.println("Series processed successfully!!!");   
        
    }
    
    public boolean validAgeRestriction(String ageRestriction){
        if((Integer.parseInt(ageRestriction) <= 18) && (Integer.parseInt(ageRestriction) > 2)){
            return true;
        }
        else{
            return false;
        }
    }
    
    public boolean searchSeries(String searchID){
        boolean found = false;
        
        for(SeriesModel series: seriesModels){
            if (searchID.equals(series.getSeriesId())){
                found = true;
                System.out.println("SERIES ID: " + series.getSeriesId());
                System.out.println("SERIES NAME: " + series.getSeriesName());
                System.out.println("SERIES AGE RESTRICTION: " + series.getSeriesAge());
                System.out.println("SERIES NUMBER OF EPISODES: " + series.getSeriesNumberOfEpisodes());
                return found;
            }
        }
        
        if(!found){ 
            
            System.out.printf("Series with Series Id: %s was not found1\n", searchID);
            return found;
        }
        
        System.out.println("-".repeat(60));
        return found;
    }
    
    public void updateSeries(String updateID, String newseriesName, String newSeriesAge, String newseriesNumEpisodes){
        
        for(SeriesModel series: seriesModels){
            
            if (updateID.equals(series.getSeriesId())){
                
                series.setSeriesName(newseriesName);
                series.setSeriesAge(newSeriesAge);
                series.setSeriesNumberOfEpisodes(newseriesNumEpisodes);
                
            }
        }
          
    }
    
    public void DeleteSeries(String idtoDelete, String reply){
        
        
        if(reply.equals("y") || reply.equals("Y")){
        
                for(int i = 0; i < seriesModels.size(); i++){
                SeriesModel series = seriesModels.get(i);
                if(series.getSeriesId().equals(idtoDelete)){
                    //Deleting the current element fro array seriesmodels when ID's match
                    try{
                    seriesModels.remove(series);
                    }
                    catch(Exception e){
                        System.out.println("Could not delete.");
                    }
                }
            }
        
            System.out.println("-".repeat(60));
            System.out.printf("Series with Series Id: %s WAS deleted!\n", idtoDelete);
            System.out.println("-".repeat(60));
            
        }
          
    }
    
    public void seriesReport(){
        int count = 1;
        for(SeriesModel series: seriesModels){
            System.out.printf("Series %d\n",count);
            System.out.println("-".repeat(60));
            System.out.println("SERIES ID: " + series.getSeriesId());
            System.out.println("SERIES NAME: " + series.getSeriesName());
            System.out.println("SERIES AGE RESTRICTION: " + series.getSeriesAge());
            System.out.println("SERIES NUMBER OF EPISODES: " + series.getSeriesNumberOfEpisodes());
            System.out.println("-".repeat(60));
            
            count++;
        }
    }
    
}
