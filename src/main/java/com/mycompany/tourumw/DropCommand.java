package com.mycompany.tourumw;
/**
 * Drop an item into the location.
 * @author Colin Chu
 */
//“I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.”
public class DropCommand implements UserInputCommand {
        private String itemName = "";
        /**
         * Drop an item!
         * @param itemName 
         */
        public DropCommand(String itemName) {
            String[] itemn = itemName.split("d ");
            this.itemName = itemn[1];
        }
    
        /**
         * Drops an item from the backpack into the location.
         * @param ts is TourStatus.
         * @return confirmation.
         */
	@Override
	public String carryOut(TourStatus ts) {
		ts.dropItemFromBackpack(itemName);
		return "You dropped: " + itemName + " in " + ts.getCurrentLocation().getName() + ".";
	}

}
