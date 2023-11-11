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
           String[] itemn = null;
		if (itemName.startsWith("d ")) {
                    itemn = itemName.split("d ");
                } else if (itemName.startsWith("drop ")) {
                    itemn = itemName.split("drop ");
                }
                this.itemName = itemn[1];
        }
    
        /**
         * Drops an item from the backpack into the location.
         * @param ts is TourStatus.
         * @return confirmation.
         */
        //do not drop a nonexistent item!
	@Override
	public String carryOut(TourStatus ts) {
		if (ts.dropItemFromBackpack(itemName) == null) {
                    return null;
                } else {
                    return "You dropped: " + itemName + " in " + ts.getCurrentLocation().getName() + ".";
                }
		
	}

}
