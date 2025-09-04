/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


package tvseriesapplication;
import java.util.Scanner;

public class TVSeriesApplication {
    
    public static void main(String[] args) {
        
        Series series = new Series();
                
        boolean running = true;
        Scanner scan = new Scanner(System.in); 
        
        //Printing the menu to the user
        System.out.println("LATEST SERIES - 2025");
        System.out.print("**************************************************\n");
        
        
        while(running){
            System.out.println("Enter (1) to launch menu or any other key to exit.");
            if(scan.nextLine().equals("1")){
                
                System.out.println("Please Select One of the following menu items:");

                System.out.println("(1) Capture a new series.");
                System.out.println("(2) Search for a series.");
                System.out.println("(3) Update series age restriction");
                System.out.println("(4) Delete a series.");
                System.out.println("(5) Print series report - 2025");
                System.out.println("(6) Exit Application.");
            
            String MenuChoice = scan.nextLine();
            if (MenuChoice.equals("1")){
                System.out.println("CAPTURE A NEW SERIES");
                System.out.print("**************************************************\n");
                System.out.println("Enter the Series ID: ");
                String seriesID = scan.nextLine();

                System.out.println("Enter the Series Name: ");
                String seriesName = scan.nextLine();
                
                System.out.println("Enter the age restriction: ");
                String seriesAge = scan.nextLine();
                
                while (!series.validAgeRestriction(seriesAge)){
                    System.out.println("You have entered an invalid Series Age!!! "); 
                    System.out.println("Please re-enter a valid series age>> ");
                    seriesAge = scan.nextLine();
                }
                
                System.out.println("Enter the number of episodes for " + seriesName + ":");
                String seriesnumEpisodes = scan.nextLine();
                
                series.CaptureSeries(seriesID, seriesName, seriesAge, seriesnumEpisodes);
            }
            else if(MenuChoice.equals("2")){
                System.out.println("Enter the series id to search: ");
                System.out.println("-".repeat(60));
                
                String seriesID = scan.nextLine();
                
                series.searchSeries(seriesID);
            }
            else if(MenuChoice.equals("3")){
                System.out.println("Enter the series id to update: ");
                String seriesID = scan.nextLine();
                
                System.out.println("Enter the series name: ");
                String seriesName = scan.nextLine();
                
                String seriesAgeRestriction;
                while (true) {
                    System.out.println("Enter the age restriction: ");
                    seriesAgeRestriction = scan.nextLine();
                    
                    if (series.validAgeRestriction(seriesAgeRestriction)) break;
                    System.out.println("Invalid age! Please try again.");
                }
                
                System.out.println("Enter the number of episodes: ");
                String seriesnumEpisodes = scan.nextLine();
                series.updateSeries(seriesID, seriesName, seriesAgeRestriction, seriesnumEpisodes );
            }
            else if(MenuChoice.equals("4")){
                System.out.println("Enter the series id to delete:");
                String idtoDelete = scan.nextLine();

                System.out.printf("Are you sure you want to delete series %s from the system? Yes (y) to delete.\n", idtoDelete);
                String reply = scan.nextLine(); 
                series.DeleteSeries(idtoDelete, reply);
            }
            else if(MenuChoice.equals("5")){
                series.seriesReport();
            }

        }
        else{
            System.out.println("Exiting Application...");
            running = false;
                    
            System.exit(0);
        }
        
    }
        
    }
    
}
