/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


package tvseriesapplication;
import java.util.Scanner;
/**
 *
 * @author aaron
 */
public class TVSeriesApplication {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    
        Menu();
        
    }
    
    public static void Menu(){
        Scanner Scan = new Scanner(System.in);
        
        //Printing the menu to the user
        System.out.println("LATEST SERIES - 2025");
        System.out.print("**************************************************\n");
        System.out.println("Enter (1) to launch menu or any other key to exit.");
        
        if(Scan.nextLine().equals("1")){
            System.out.println("Please Select One of the following menu items:");
            
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");

        }
        else{
            System.out.println("Exiting Application...");
        }
        
    }
    
}
