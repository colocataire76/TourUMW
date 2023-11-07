package com.mycompany.tourumw;

import java.util.ArrayList;

/**
 * This is the status of the tour for the user. This contains the current location and the campus itself.
 * @version 0.01
 * @author Colin Chu
 */

// CPSC 240 Sec 3

public class TourStatus {
	// I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.
    private Campus campus;
    private Location currentLocation = new Location();
    private ArrayList<Item> backpack = new ArrayList<>();
    /**
     * Creates the campus object.
     */
    public TourStatus() {
        Location loc = new Location();
        campus = new Campus(loc, "");
    }
    /**
     * Set the campus from TourUMW.
     * @param campus is the campus returned from setUpCampus.
     */
    public void setCampus(Campus campus){
        campus = this.campus;
    }
    /**
     * Get the campus. 
     * @return the campus.
     */
    public Campus getCampus() {
        return campus;
    }
    /**
     * Set the current location.
     * @param loc is the location the user will be in.
     */
    public void setCurrentLocation(Location loc){
        currentLocation = loc;
    }
    /**
     * Return the current location.
     * @return the current location.
     */
    public Location getCurrentLocation() {
        return currentLocation;
    }
    // Professor's task:
    // updateTourLocation(dir): accepts current direction and updates the user’s current location. 
    // This method needs to first figure out if the user can go that direction and then if so, move the user.
    /**
     * This checks if the user can go to a new location. If the user can go there, set the corresponding location as the current location.
     * @param dir is the direction.
     */
    public void updateTourLocation(String dir){
	
	if (dir.equalsIgnoreCase("north")) {
    		dir = "n";
    	} else if (dir.equalsIgnoreCase("east")) {
    		dir = "e";
    	} else if (dir.equalsIgnoreCase("west")) {
    		dir = "w";
    	} else if (dir.equalsIgnoreCase("south")) {
    		dir = "s";
    	} 
	
    	Location loc = currentLocation.leaveLocation(dir);
    	currentLocation = loc;
	System.out.println(currentLocation.getName() + "\n");
	if (currentLocation.getVisited()) {
        	System.out.println("You have visited this location before.\n");
	} else {
		System.out.println(currentLocation.getDescription() + "\n");
		currentLocation.setVisited(true);
        }

    }
    
    /**
     * Adds an item to the backpack.
     * @param item 
     */
    public void addToBackpack(Item item) {
    	backpack.add(item);
    }
    
    /**
     * Removes an item form the backpack.
     * @param item 
     */
    public void removeFromBackpack(Item item) {
    	backpack.remove(item);
    }
    
    /**
     * Drops an item from the backpack.
     * @param name
     * @return 
     */
    public Item dropItemFromBackpack(String name) {
        Item it = null;
        for (int i = 0; i < backpack.size(); i++){
            if (backpack.get(i).getName().equalsIgnoreCase(name))
                it = backpack.get(i);
        }
        backpack.remove(it);
        currentLocation.addItem(it);
        return it;
    }
    
    /**
     * Pick up an item from the current location.
     * @param name
     * @return 
     */
    public Item pickupItemFromLocation(String name) {
        Item it = null;
        for (int i = 0; i < backpack.size(); i++){
            if (backpack.get(i).getName().equalsIgnoreCase(name))
                it = backpack.get(i);
        }
        backpack.add(it);
    	System.out.println("You got the " + currentLocation.getItemNamed(name).getName());
    	System.out.println(currentLocation.getItemNamed(name).getMessage());
        currentLocation.removeItem(it);
    	return currentLocation.getItemNamed(name);
    }
    
    /**
     * List all backpack items.
     * @return a string of backpack items.
     */
    public String listBackpackItems() {
    	String list = "You have:\n";
        if (backpack.isEmpty()) {
            list = "You have no items!";
            return list;
        }
    	for (int i = 0; i < backpack.size(); i++) {
    		list += backpack.get(i).getName() + "\n";
    	}
    	return list;
    }
    
    /**
     * Get an item from the backpack.
     * @param name
     * @return an item.
     */
    public Item getItemFromBackpack(String name) {
        Item it = null;
        for (int i = 0; i < backpack.size(); i++){
            if (backpack.get(i).getName().equalsIgnoreCase(name))
                it = backpack.get(i);
        }
        return it;
    }
}
