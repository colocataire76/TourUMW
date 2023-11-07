package com.mycompany.tourumw;
/**
 * Move around with n s e or w.
 * @author Colin Chu
 */
//“I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.”
public class MovementCommand implements UserInputCommand {
	private String dir = "";
	
	public MovementCommand(String dir) {
		this.dir = dir;
	}
	
        /**
         * Parses the direction, and gives a description of it.
         * @param ts
         * @return 
         */
        @Override
	public String carryOut(TourStatus ts) {
            ts.updateTourLocation(dir);
    	    return ts.getCurrentLocation().getDescription();
	}
}
