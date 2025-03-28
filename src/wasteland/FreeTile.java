package wasteland;

/**
 * Represents a FreeTile such as Go or Free Parking, or in our case The Refuge and The Wastes.
 * Not purchasable and has special behaviour for those specific tiles.
 * @author Kathryn
 * @author James
 */
public class FreeTile extends Tile {

    public FreeTile(String areaName) {
        super(areaName, false);
    }

    @Override
    public void displayInfo() {
    	System.out.println(getAreaName() + ": Special tile with no purchasable status.  Take a breather.");
    }
}
