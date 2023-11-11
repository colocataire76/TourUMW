package com.mycompany.tourumw;

/**
 * Pick up an item from the location and add it to the backpack.
 * @author Colin Chu
 */
// “I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.”
public class PickupCommand implements UserInputCommand {
        private String itemName = "";
	public PickupCommand(String itemName) {
            String[] itemn = null;
		if (itemName.startsWith("p ")) {
                    itemn = itemName.split("p ");
                } else if (itemName.startsWith("pickup ")) {
                    itemn = itemName.split("pickup ");
                }
                this.itemName = itemn[1];
	}
        // do no crash on picking up nonexistent item
	@Override
	public String carryOut(TourStatus ts) {
            if (ts.pickupItemFromLocation(itemName) == null) {
                return null;
            } else {
                return ts.getItemFromBackpack(itemName).getMessage();
            }
	}

}
