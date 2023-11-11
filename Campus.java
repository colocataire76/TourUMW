package com.mycompany.tourumw;
import java.util.Hashtable;

/**
 * This is the place of the tour. It contains the name,
 * @author Colin Chu
 * @version 0.01
 */

// CPSC 240 Sec 3

// Professor's task:
// This class represents the place of the tour. 
// It contains a name, a Hashtable of locations and a starting point of the tour.
public class Campus {
	// I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.
  /**
   * Create four variables.
   * @var name holds the name of the college or university.
   * @var locations contains locations in the campus in the form of a Hashtable.
   */
    private String name = " ";
    private static String filename = " ";
    private Hashtable<String,Location> locations = new Hashtable<>();
    private Location startingLocation = new Location();
    
  /**
   * Default constructor
   */
  public Campus() { 
    name = null;
    filename = null;
  }
  
  /**
   * Parameterized constructor
   * @param name modifies the name variable.
   * @param entry adds 
   */
  public Campus(Location entry,String name){
    this.name = name;
    this.addLocation(entry);
    startingLocation = locations.get(entry.getName());
  }
  
  /**
   * Adds a location to the Hashtable
   * @param loc will be added to the Hashtable
   */
  public void addLocation(Location loc) {
    locations.put(loc.getName(), loc);
  }
  
  /**
   * Gets a location when given a key
   * @param name gets a key based on the query.
   * @return a location
   *
   */
  // Professor's task:
  // get a Location object given the name as a String.
  public Location getLocation(String name) {
    return locations.get(name);
  }
  
  /**
   * Remove a location when given its name
   * @param r is the location to be removed
   * 
   * Professor's task:
   * removeLocation(name): remove a Location object from the hashtable by passing the name as a String.
   */
  public void removeLocation(String r){
      locations.remove(r);
  }
  
  /**
   * Set the name of the campus.
   * @param n will be or override the name variable.
   */
  public void setCampusName(String n){
      name = n;
  }
  
   /**
   * Return the name of the campus.
   * @return the name variable.
   */
  public String getCampusName(){
      return name;
  }
   /**
    * set where the user starts
    * @param start is the location where the user starts upon loading the text time
    */
  public void setStartLocation(Location start){
      startingLocation = start;
  }
  
  /**
   * Gets the starting location of the user
   * @return the starting location
   */
  public Location getStartLocation() {
      return startingLocation;
  }
  /**
   * Return the name of the campus.
   * @return the state variable.
   */
  public String getFilename(){
      return filename;
  }

    /**
   * Set the name of the campus.
   * @param f will be or override the state variable.
   */
  public void setFilename(String f){
      filename=f;
  }
}



