package com.mycompany.tourumw;
/**
 * An interface for a command.
 * @author Colin Chu
 */
public interface UserInputCommand {
    /**
     * Carry out the command.
     * @param ts is TourStatus
     * @return anything
     */
	public abstract String carryOut(TourStatus ts);
}
