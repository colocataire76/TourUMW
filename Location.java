package com.mycompany.tourumw;

import java.util.ArrayList;


/**
 * This is a location in a campus. It contains the name, description, the visitation status, and an ArrayList of doors.
 * @version 0.01
 * @author Colin Chu 
 */

//CPSC 240 Sec 3

public class Location {
	// I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.
    private String name = " ";
    private String description = " ";
    private boolean haveVisited = false;
    private ArrayList<Door> doors = new ArrayList<>();
    private ArrayList<Item> items = new ArrayList<>();
  
    /**
     * Default constructor
     */
    public Location() { 
        name="";
    
        description="";
    }
    /**
     * Parameterized constructor
    * @param n modifies the name variable.
    *
    * @param d modifies the state variable.
    */
    public Location(String n,String d){
        this.name=n;
        this.description=d;
    }
 
    

  /**
   * Set the name of the place.
   * @param n will be or override the name variable.
   */
  public void setName(String n){
      name=n;
  }
  /**
   * Return the name of the place.
   * @return the name variable.
   */
  public String getName(){
      return name;
  }
    /**
   * Set the description of the place.
   * @param s will be or override the description variable.
   */
  public void setDescription(String s){
      description=s;
  } 
  /**
   * Return the description of the location, along with its doors and items.
   * @return the description variable.
   */
  public  String getDescription(){
      if (haveVisited) {
          return "You have visited this location before.\n\n"+ getItemsInLocation() + "\n"+ getDoorsFriendly();
      } else {
          return description + "\n\n"+ getItemsInLocation() + "\n"+ getDoorsFriendly();
      }
  }
  /**
   * Provides a description of each door.
   * @return a string description
   */
  public String getDoors() {
	  String doorlist = "";
	  for (int i = 0; i < doors.size(); i++) {
		  doorlist += doors.get(i).doorinfo() + "\n";
	  }
	  return doorlist;
  }
  
  public ArrayList<Door> getDoorsRaw(){
	  return doors;
  }
  /**
   * Provides a description of each door.
   * @return a string description
   */
  public String getDoorsFriendly() {
	  String doorlist = "";
	  for (int i = 0; i < doors.size(); i++) {
		  doorlist += doors.get(i).describe() + "\n";
	  }
	  return doorlist;
  }
  /**
   * Find the location the user can exit to. 
   * @param dir will be the direction the user is going in
   * @return a Location
   * 
   */
  //Professor's task:
  //leaveLocation(dir): given a direction (n,s,e,w), find the location you can exit to and return a Location object. 
  //Use the direction to find whether there is a door in the ArrayList which matches the valid direction and door.
  public Location leaveLocation(String dir){

	  // This is arguably more simpler.
	  String dirs = ""; 
	  for (int i = 0; i < doors.size(); i++) {
                    dirs += doors.get(i).getDirection();
		if (doors.get(i).getDirection().equals(dir)){
                    return doors.get(i).getEntering();
		}
	  }
	  if (!dirs.contains(dir)) {
		  System.err.println("You cannot go there.");
		  return this;
	  }
	  return this;
		  
	
// This is another solution based on what I tried in TourStatus. While understandable, it is more convoluted.
	
//  	String doorlist = this.getDoors();
//  	Scanner doorscn = new Scanner(doorlist);
//  	while (doorscn.hasNextLine()) {
//  		String line = doorscn.nextLine();
//  		if (line.endsWith(" " + dir)) {
//  			String dest = doorscn.nextLine();
//  			String[] dests = dest.split(": ");
//  			for (int i = 0; i < doors.size(); i++) {
//  				if (doors.get(i).getEntering().getName().equals(dests[1])) {
//  					Location loc = doors.get(i).getEntering();
//  					doorscn.close();
//  					return loc;
//  				}
//  			}
//  			break;
//  		}
//  		
//  	}
//  	doorscn.close();
//  	return null;
  }
  /**
   * Adds a door (usually one adds two of these)
   * @param door is based on the door constructor and will be added
   */
  public void addDoor(Door door) {
      doors.add(door);
  }
  /**
   * Add an item.
   * @param item
   */
  public void addItem(Item item) {
	  items.add(item);
  }
  /**
   * Remove an item.
   * @param item
   */
  public void removeItem(Item item) {
	  items.remove(item);
  }
  public Item getItemNamed(String name) {
            String iteml = "";
	  Item it;
	  for (int i = 0; i < items.size(); i++) {
		  it = items.get(i);
		  if (it.getName().equals(name)) {
                      iteml += it.getName();
			  return it;
		  } 
	  }
          if (!iteml.contains(name)) {
              System.err.println("There is no " + name + " here.");
          }
	  return null;
  }
  
  public String getItemsInLocation() {
	  String itemlist = "Looking around, you find:\n";
	  if (items.size() == 0) {
              itemlist += "No items in this location!\n";
          } else {
              for (int i = 0; i < items.size(); i++) {
		  itemlist += items.get(i).getName() + "\n";
            }
          }
	  return itemlist;
  }
  /**
   * Change hasVisited to desired state
   * @param bool is a boolean, if the name wasn't obvious enough
   */
  public void setVisited(boolean bool) {
	  this.haveVisited = bool;
  }
  
  /**
   * Returns hasVisited
   * @return hasVisited, a boolean
   */
  public boolean getVisited() {
  	return this.haveVisited;
  }
 }
