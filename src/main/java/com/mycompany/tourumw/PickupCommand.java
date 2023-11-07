package com.mycompany.tourumw;

/**
 * Pick up an item from the location and add it to the backpack.
 * @author Colin Chu
 */
// “I hereby declare upon my word of honor that I have neither given nor received unauthorized help on this work.”
public class PickupCommand implements UserInputCommand {
        private String itemName = "";
	public PickupCommand(String itemName) {
		String[] itemn = itemName.split("p ");
                this.itemName = itemn[1];
	}
	@Override
	public String carryOut(TourStatus ts) {
            ts.pickupItemFromLocation(itemName);
		return ts.getItemFromBackpack(itemName).getMessage();
	}

}
