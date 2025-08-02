/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


package tvseriesapplication;
import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author aaron
 */
public class TVSeriesApplication {
    static ArrayList<SeriesModel> SeriesModels = new ArrayList<>();
    
    public static void main(String[] args) {
        
        Menu();
        
    }
    
    public static void Menu(){
        boolean running = true;
        Scanner Scan = new Scanner(System.in);
        
        //Printing the menu to the user
        System.out.println("LATEST SERIES - 2025");
        System.out.print("**************************************************\n");
        
        
        while(running){
            System.out.println("Enter (1) to launch menu or any other key to exit.");
        if(Scan.nextLine().equals("1")){
            System.out.println("Please Select One of the following menu items:");
            
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            
            String MenuChoice = Scan.nextLine();
            if (MenuChoice.equals("1")){
                CaptureSeries();
            }
            else if(MenuChoice.equals("2")){
                findSeries();
            }

        }
        else{
            System.out.println("Exiting Application...");
            running = false;
                    
            System.exit(0);
        }
        
    }
    }
    
    public static void CaptureSeries(){
        Scanner CaptureScan = new Scanner(System.in);
        
        System.out.println("CAPTURE A NEW SERIES");
        System.out.print("**************************************************\n");
        System.out.println("Enter the Series ID: ");
        String SeriesID = CaptureScan.nextLine();
        System.out.println("Enter the Series Name: ");
        String SeriesName = CaptureScan.nextLine();
        System.out.println("Enter the Series age restriction: ");
        String SeriesAge = CaptureScan.nextLine();
        
        //continuously prompting user to input valid age restriction until valid
        //TODO: use regex to check the input contains only numbers
        while (!((Integer.parseInt(SeriesAge) <= 18) && (Integer.parseInt(SeriesAge) > 2))){
            System.out.println("You have entered an invalid Series Age!!! "); 
            System.out.println("Please re-enter a valid series age>> ");
            SeriesAge = CaptureScan.nextLine();
        }
        
        System.out.println("Enter the number of episodes for " + SeriesName + ":");
        String NumEpisodes = CaptureScan.nextLine();
        
        SeriesModel newSeries = new SeriesModel(SeriesID, SeriesName, SeriesAge, NumEpisodes);
        SeriesModels.add(newSeries);
        System.out.println("Series processed successfully!!!");   
        
    } 
    
    public static void findSeries(){
        boolean found = false;
        System.out.println("Enter the series id to search: ");
        System.out.println("-".repeat(60));
        Scanner scanID = new Scanner(System.in);
        
        String SearchID = scanID.nextLine();
        
        for(SeriesModel series: SeriesModels){
            if (SearchID.equals(series.getSeriesId())){
                found = true;
                //System.out.println("Series Found! ");
                //System.out.println("Series Details: ");
                System.out.println("SERIES ID: " + series.getSeriesId());
                System.out.println("SERIES NAME: " + series.getSeriesName());
                System.out.println("SERIES AGE RESTRICTION: " + series.getSeriesAge());
                System.out.println("SERIES NUMBER OF EPISODES: " + series.getSeriesNumberOfEpisodes());
            }
        }
        
        if(!found) System.out.printf("Series with Series Id: %s was not found1\n", SearchID);
        
        System.out.println("-".repeat(60));
        
    }
    
    
}
