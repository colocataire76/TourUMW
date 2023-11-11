package com.mycompany.tourumw;
/**
 * List backpack items.
 * @author Colin Chu
 */
// “I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.”
public class BackpackCommand implements UserInputCommand {
    
        public BackpackCommand() {
            
        }
        
        /**
         * List all backpack items.
         * @param ts is the TourStatus.
         * @return a string of items.
         */
        @Override
        public String carryOut(TourStatus ts) {
        	return ts.listBackpackItems();
        }
}
