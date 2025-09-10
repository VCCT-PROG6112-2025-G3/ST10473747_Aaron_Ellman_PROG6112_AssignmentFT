package tvseriesapplication;

import java.util.ArrayList; //importing arraylist utility for use of storing all the series

public class Series {

    private ArrayList<SeriesModel> seriesModels;
    
    //accessor(getter) for returning the arraylist that holds each captured series
    public ArrayList<SeriesModel> getSeriesModels() {
        return seriesModels;
    }
    
    //constructor of series to create the array of seriesmodels
    public Series(){
        this.seriesModels = new ArrayList<>();
    }
    
    public void CaptureSeries(String seriesID, String seriesName, String seriesAge, String numEpisodes){
        
        //continuously prompting user to input valid age restriction until valid
        //TODO: use regex to check the input contains only numbers
        
        SeriesModel newSeries = new SeriesModel(seriesID, seriesName, seriesAge, numEpisodes);
        seriesModels.add(newSeries);
        System.out.println("Series processed successfully!!!");   
        
    }
    
    //checking the age restriction is valid(between 2 - exclusive and 18 inclusive)
    public boolean validAgeRestriction(String ageRestriction){
        if((Integer.parseInt(ageRestriction) <= 18) && (Integer.parseInt(ageRestriction) > 2)){
            return true;
        }
        else{
            return false;
        }
    }
    
    //searching for a series within the seriesmodels array with the corresponding id and printing its details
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
        //when the series is not found for whatever reason the message gets printed
        if(!found){ 
            
            System.out.printf("Series with Series Id: %s was not found1\n", searchID);
            return found;
        }
       
        System.out.println("-".repeat(60));
        return found;
    }
    
    /*method to update the series chosen, found by matching id's 
    and gettin user input for updated values
    */
    public void updateSeries(String updateID, String newseriesName, String newSeriesAge, String newseriesNumEpisodes){
        
        for(SeriesModel series: seriesModels){
            
            if (updateID.equals(series.getSeriesId())){
                
                series.setSeriesName(newseriesName);
                series.setSeriesAge(newSeriesAge);
                series.setSeriesNumberOfEpisodes(newseriesNumEpisodes);
                
            }
        }
          
    }
    
    /*deleting the series by searching for the id in the array and matching it 
    and only deleting if the users makes a confirmation*/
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
            
            //printing to show successful deletion
            System.out.println("-".repeat(60));
            System.out.printf("Series with Series Id: %s WAS deleted!\n", idtoDelete);
            System.out.println("-".repeat(60));
            
        }
          
    }
    
    //prints a report for each series by looping through them and printing each attribute and its value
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

//==============================================================================
//================================END OF FILE===================================
//==============================================================================