package com.mycompany.tourumw;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 * For touring a virtual campus.
 * @version 0.01
 * @author Colin Chu
 */

// CPSC 240 Sec 3

public class TourUMW {
	// I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.
    TourStatus tours = new TourStatus();
    /**
     * main
     * The main method uses promptUser to manage requests.
     * @param args is not used
     */
    public static void main(String[] args) {
            
            TourUMW tourumw = new TourUMW();
            
            System.out.println("Welcome to the virtual UMW tour!");
            System.out.println("WARNING: This is a development stage program, and there WILL be bugs.\nIt may not even run AT ALL.\n\n");
            System.out.println("Though this was originally made for UMW, theoretically you should be able to tour any college or university with this program.");
            System.out.println("It is recommended to load a text file containing the campus data first.\n\n");
           Scanner in = new Scanner(System.in);
        try {
            String userdemand = "";
            while (!"q".equals(userdemand)) {
                // umw_campus_2.txt
                System.out.println("You can:\nEnter a text filename ending in .txt\n[q]uit\nCheck your [b]ackpack\n[p]ick up or [d]rop an item\nGo [n]orth, [s]outh, [e]ast, or [w]est: ");
                userdemand = in.nextLine();
                UserInputCommand u = tourumw.promptUser(userdemand);
                if (u != null) {
                    String ustr = u.carryOut(tourumw.tours);
                    if (ustr != null) {
                        System.out.println(ustr);
                    } 
                } else {
                    System.err.println("Unknown request. Please try again.");
                }
            }
        } catch (IllegalArgumentException error) {
            System.err.println(error.getMessage());
        }
    }
    
    /**
     * promptUser
     * @param input is the inputted request
     * @return READY.
     */
    // umw_campus_input.txt
    public UserInputCommand promptUser(String input){
        try {
        // If there is a text file name, read it in.
        if (input.endsWith(".txt")){
            System.out.println("Text file: Reading...");
            // Kick the user out of this method if a file is not found.
            Scanner sc = new Scanner(new File(input));
            if (setUpCampus(sc) == null) {
                tours.getCampus().setFilename(input);
            	System.err.println("There's no file called " + input + ".");
            	return null;
            } else {
            	System.out.println("Done! Have fun exploring!");
            	System.out.println(tours.getCurrentLocation().getName() + "\n");
            	System.out.println(tours.getCurrentLocation().getDescription() + "\n");
                
            	tours.getCurrentLocation().setVisited(true);
            }
        }
        
        // Assume the input is a direction. 
        else if (input.equalsIgnoreCase("n") || input.equalsIgnoreCase("e") || input.equalsIgnoreCase("w") || input.equalsIgnoreCase("s") || input.equalsIgnoreCase("north") || input.equalsIgnoreCase("east") || input.equalsIgnoreCase("west") || input.equalsIgnoreCase("south")) {
            MovementCommand move = new MovementCommand(input);
            return move;

        }
        
        
        // Terminate the game on "quit" or "q"
        else if (input.equalsIgnoreCase("quit") || input.equalsIgnoreCase("q")) {
            System.out.println("Bye.");
            System.exit(0);
        }
        else if (input.startsWith("d ") || input.startsWith("drop ")) {
            DropCommand drop = new DropCommand(input);
            return drop;
        }
        else if (input.startsWith("p ") || input.startsWith("pickup ")) {
            PickupCommand pick = new PickupCommand(input);
            return pick;
        }
        else if (input.equalsIgnoreCase("b") || input.equalsIgnoreCase("backpack")) {
            BackpackCommand back = new BackpackCommand();
            return back;
        }
        else {
            InvalidCommand err = new InvalidCommand("Unknown Request");
            return err;
        }
        } catch (IOException error) {
            System.err.println(error.getMessage());
            System.err.println("I can only wish to bend this and the other classes to my will.");
        }
        return null;
    }
    
    /**
     * Set up the campus based on text file
     * @param sc is the text file and scanner
     * @throws FileNotFoundException when the file does not exist
     * @throws IOException when input or output does something wrong.
     * @return the campus
     */
    public Campus setUpCampus(Scanner sc) throws FileNotFoundException, IOException{
        // Start the show.
        Campus col = new Campus();
        tours.setCampus(col);
        try {
        
        Location loctest = new Location();
        Location loc1 = new Location();
        Location loc2 = new Location();
        Door doortest;
        Item it = new Item();
        // Read the campus name.
        
        String n = sc.nextLine();
        tours.getCampus().setCampusName(n);
        String nl = sc.nextLine();
        // If three ***** are found, the loop will break.
        int count = 0;
        if (nl.contains("*****")) {
            count += 1;
        } else {
        	System.err.println("This is not campus data!");
        	tours.getCampus().setCampusName(null);
        	tours.setCampus(null);
        	sc.close();
        	return null;
        }
        
        while ((nl = sc.nextLine()) != null) {
            if (nl.contains("*****")) {
                count += 1;
            }
            
            /**
             * each if else statement had a copy of the loop code 
             * to make it easier to debug while reading campus data
             */
            if ("Locations:".equals(nl)) {
                // Two vars for the descriptions.
                // Placename for the name.
                
                String placename = "";
                String desc1 = "";
                String desc2 = "";
                
                placename = sc.nextLine();
                desc1 = sc.nextLine();
                
                while (!desc2.contains("+++")) {
                        desc1 += desc2 + " ";
                        desc2 = sc.nextLine();
                    }
                
                // Set up the first location.
                loc1.setName(placename);
                loc1.setDescription(desc1);
                tours.getCampus().addLocation(loc1);
                tours.getCampus().setStartLocation(tours.getCampus().getLocation(placename));
                desc2 = "";
                tours.setCurrentLocation(tours.getCampus().getStartLocation());
                // The second location.
                placename = sc.nextLine();
                
                desc1 = sc.nextLine();
                
                while (!desc2.contains("+++")) {
                        desc1 += desc2 + " ";
                        desc2 = sc.nextLine();

                    }
                
                // Set this one up too.
                loc2.setName(placename);
                loc2.setDescription(desc1);
                placename = "";
                desc1 = "";
                desc2 = "";
                tours.getCampus().addLocation(loc2);;
                
                // For some reason, people say I shouldn't generate new objects with new names and numbers per loop.
                while (!"*****".equals(nl)){
                
                    placename = sc.nextLine();
                    
                    // failsafe for ***** number one
                    if ("*****".equals(placename)) {
                        count += 1;
                        break;
                    }

                    desc1 = sc.nextLine();

                    loctest.setName(placename);
                
                    while (!desc2.contains("+++")) {
                        desc1 += desc2 + " ";
                        desc2 = sc.nextLine();

                    }
                    tours.getCampus().addLocation(loctest);
                    tours.getCampus().getLocation(placename).setDescription(desc1);
                    placename = "";
                    desc1 = "";
                    desc2 = "";
                    loctest = new Location("","");
                    
                }
            }
            if ("Doors:".equals(nl)) {
                // in general, the first line is the location being left, and the third line is the destination

                String goout = sc.nextLine();

                String dir = sc.nextLine();

                String goin = sc.nextLine();

                // this extra nextLine skips the +++
                sc.nextLine();
                
                // the door is added to the location being left
                doortest = new Door(dir,tours.getCampus().getLocation(goout),tours.getCampus().getLocation(goin));
                tours.getCampus().getLocation(goout).addDoor(doortest);
                
                
                while (!"*****".equals(nl)) {
                    goout = sc.nextLine();
                    
                    // failsafe for ***** number two
                    if ("*****".equals(goout)) {
                        count += 1;
                        break;
                    }
                    dir = sc.nextLine();    
                    goin = sc.nextLine();
                    sc.nextLine();
                    doortest = new Door(dir,tours.getCampus().getLocation(goout),tours.getCampus().getLocation(goin));
                    tours.getCampus().getLocation(goout).addDoor(doortest);
                }
            }
            
            if ("Items:".equals(nl)) {
            	String itemname = "";
            	String itemmsg1 = "";
            	String itemmsg2 = "";
            	String itemloc = "";
            	while (!"*****".equals(nl)){
                    
                    itemname = sc.nextLine();
                    
                    // failsafe for ***** number one
                    if ("*****".equals(itemname)) {
                        count += 1;
                        break;
                    }
                    itemloc = sc.nextLine();
                    itemmsg1 = sc.nextLine();

                    it.setName(itemname);
                
                    while (!itemmsg2.contains("+++")) {
                        itemmsg1 += itemmsg2 + " ";
                        itemmsg2 = sc.nextLine();

                    }
                    it.setMessage(itemmsg1);
                    tours.getCampus().getLocation(itemloc).addItem(it);
                    itemname = "";
                    itemmsg1 = "";
                    itemmsg2 = "";
                    itemloc = "";
                    it = new Item();
                }
            }
            // break loop here
            if (count == 4) {
                break;
            }
            
            
        }
        sc.close();
        } catch (NumberFormatException error){
            System.err.println(error.getMessage());
            System.err.println("I can only wish to bend this and the four other classes to my will. Apparently, something went wrong with the I/O.");
            return null;
        }
        return tours.getCampus();
    }
    
    public TourStatus getTours(){
        return tours;
    }

}