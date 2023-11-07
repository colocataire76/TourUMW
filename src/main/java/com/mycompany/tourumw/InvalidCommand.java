package com.mycompany.tourumw;
/**
 * Runs when a command is invalid.
 * @author Colin Chu
 */
// “I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.”
public class InvalidCommand implements UserInputCommand {
        /**
         * A catch-all for incorrect input.
         * @param invalidCommand 
         */
        public InvalidCommand(String invalidCommand){
                System.err.println("We don't do " + invalidCommand + " here.");
                
        }
        /**
         * A catch-all for incorrect input.
         * @param ts is TourStatus.
         * @return A list of commands.
         */
	@Override
	public String carryOut(TourStatus ts) {
		// TODO Auto-generated method stub
		return "Enter a text filename ending in .txt, [q]uit, check your [b]ackpack, [p]ick up or [d]rop an item, or go [n]orth, [s]outh, [e]ast, or [w]est.";
	}

}
