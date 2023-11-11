package com.mycompany.tourumw;

/**
 * This is a constructor for a door, containing two locations and a direction string.
 * @version 0.01
 * @author Colin Chu
 * 
 * 
 */

// CPSC 240 Sec 3

//I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.

// Task from professor:
// This class represents a door between locations. 
// It contains a direction, the location from which the user is leaving and the location to which the user is going. 
// Each physical door will be represented by two door objects within the program. 
// For example, if a user can be in double drive and walk to the bell tower, 
// then one door object will represent walking north from double drive to the bell tower.
// A second door object will represent walking south from the bell tower to double drive.

public class Door {
    private String direction;
    private Location leavingLocation;
    private Location enteringLocation;
    /**
     * Normal constructor
     */
    public Door() {
        direction = "";
        leavingLocation.setName("");
        enteringLocation.setName("");
    }
    /**
     * Parameterized constructor
     * @param dir direction
     * @param leave leaving location
     * @param enter entering location
     */
    public Door(String dir, Location leave, Location enter){
        direction = dir;
        leavingLocation = leave;
        enteringLocation = enter;
    }
    /**
     * Find where the user can go based on direction.
     * @return a toString-esque string with a direction and destination
     */
    public String doorinfo(){
        return "Direction: " + direction + "\nDestination: " + enteringLocation.getName();
    }
    
    /**
     * Provides a user-readable description of where they can go.
     * @return a string description
     */
    public String describe() {
    	
    	return "You can go to " + enteringLocation.getName() + " by inputting [" + direction + "]";
    }
    
    /**
     * get the leaving location
     * @return the location being left
     */
    public Location getLeaving() {
        return leavingLocation;
    }
    /**
     * set the leaving location
     * @param leave is the location being left
     */
    public void setLeaving(Location leave){
        leavingLocation = leave;
    }
    /**
     * get the entering location
     * @return the location being entered
     */
    public Location getEntering() {
        return enteringLocation;
    }
    /**
     * set the entering location
     * @param enter is the location being entered
     */
    public void setEntering(Location enter) {
        enteringLocation = enter;
    }
    /**
     * getDirection returns the door's direction
     * @return the direction
     */
    public String getDirection() {
        return direction;
    }
    
    /**
     * setDirection sets the door's direction
     * @param dir will change the direction
     */
    public void setDirection(String dir) {
        direction = dir;
    }
}
