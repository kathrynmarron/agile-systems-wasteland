package monopolyFour.src.wasteland;

/**
 * Represents a FreeTile such as Go or Free Parking.
 * Not purchasable and has special behavior for those specific tiles.
 */
public class FreeTile extends Tile {

    public FreeTile(String areaName) {
        super(areaName, false);
    }

    @Override 
    public void displayInfo() {
        System.out.println(getAreaName() + ": Special tile with no purchasable status.");
    }
}
