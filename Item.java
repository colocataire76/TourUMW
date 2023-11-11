package com.mycompany.tourumw;

import java.util.Scanner;
/**
 * An item with a name and message.
 * @author Colin Chu
 */
// “I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.”
public class Item {
	private String name = "";
	private String message = "";
	/**
         * 
         */
	public Item() {
		name = "";
		message = "";
	}
        /**
         * An item with a name and scanner. The scanner is unused.
         * @param s 
         */
	public Item(Scanner s) {
		
	}
	
        /**
         * Get the name
         * @return name
         */
	public String getName() {
		return name;
	}
	
        /**
         * Set the name
         * @param name 
         */
	public void setName(String name) {
		this.name = name;
	}
	
        /**
         * Get the message
         * @return message
         */
	public String getMessage() {
		return message;
	}
	
        /**
         * Set the message
         * @param message 
         */
	public void setMessage(String message) {
		this.message = message;
	}
}
