/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


package tvseriesapplication;
import java.util.Scanner;

//this is the main class that runs the application
public class TVSeriesApplication {
    
    //main method that runs the main loop
    public static void main(String[] args) {
        //instantiating series, scanner and setting running to true
        Series series = new Series();
                
        boolean running = true;
        Scanner scan = new Scanner(System.in); 
        
        //Printing the menu to the user
        System.out.println("LATEST SERIES - 2025");
        System.out.print("**************************************************\n");
        
        //getting their input for the menu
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
            
            String MenuChoice = scan.nextLine(); //getting their choice as a string
            
            /*performing some code based on their choice, if the choice doesnt match 
            one of the options the system exits*/
            if (MenuChoice.equals("1")){ //choice 1 - capturing a series
                
                //getting the series from the user as input to capture the series
                System.out.println("CAPTURE A NEW SERIES");
                System.out.print("**************************************************\n");
                System.out.println("Enter the Series ID: ");
                String seriesID = scan.nextLine();
                
                //getting the series name from the user as input to capture
                System.out.println("Enter the Series Name: ");
                String seriesName = scan.nextLine();
                
                //continuously asking for input for the age restriction until it is valid
                System.out.println("Enter the age restriction: ");
                String seriesAge = scan.nextLine();
                
                while (!series.validAgeRestriction(seriesAge)){
                    System.out.println("You have entered an invalid Series Age!!! "); 
                    System.out.println("Please re-enter a valid series age>> ");
                    seriesAge = scan.nextLine();
                }
                
                //getting the number of episodes from the user as input to capture the series
                System.out.println("Enter the number of episodes for " + seriesName + ":");
                String seriesnumEpisodes = scan.nextLine();
                
                series.CaptureSeries(seriesID, seriesName, seriesAge, seriesnumEpisodes);
            }
            else if(MenuChoice.equals("2")){ //choice 2 - searching for a series
                //getting the series from the user as input to search with
                System.out.println("Enter the series id to search: ");
                System.out.println("-".repeat(60));
                
                String seriesID = scan.nextLine();
                
                series.searchSeries(seriesID);
            }
            else if(MenuChoice.equals("3")){ //choice 3 - updating the properties of a series
                //getting the series id from the user as input
                System.out.println("Enter the series id to update: ");
                String seriesID = scan.nextLine();
                
                //getting the name of the series from the user as input
                System.out.println("Enter the series name: ");
                String seriesName = scan.nextLine();
                
                //continuously asking for input for the age restriction until it is valid (age > 2 and age <= 18)
                String seriesAgeRestriction;
                while (true) {
                    System.out.println("Enter the age restriction: ");
                    seriesAgeRestriction = scan.nextLine();
                    
                    if (series.validAgeRestriction(seriesAgeRestriction)) break;
                    System.out.println("Invalid age! Please try again.");
                }
                
                //getting the number of episodes from the user as input and updating
                System.out.println("Enter the number of episodes: ");
                String seriesnumEpisodes = scan.nextLine();
                series.updateSeries(seriesID, seriesName, seriesAgeRestriction, seriesnumEpisodes );
            }
            else if(MenuChoice.equals("4")){ //choice 4 - deleting a series
                //getting the series id from the user as input
                System.out.println("Enter the series id to delete:");
                String idtoDelete = scan.nextLine();

                //getting the number of episodes from the user as input and deleting the series
                System.out.printf("Are you sure you want to delete series %s from the system? Yes (y) to delete.\n", idtoDelete);
                String reply = scan.nextLine(); 
                series.DeleteSeries(idtoDelete, reply);
            }
            else if(MenuChoice.equals("5")){ //choice 4 - printing a report of the series
                series.seriesReport();
            }
            else{ //stopping the program if any other input is chosen in the menu
            System.out.println("Exiting Application...");
            
            running = false;       
            System.exit(0);
        }

        }
        
        
    }
        
    }
    
}

//==============================================================================
//================================END OF FILE===================================
//==============================================================================