package monopolyFour.src.wasteland;

/**@author jbkeown
 * 
 */
public enum Field {
	
	
	//
    FOOD_PRODUCTION(Colour.GREEN),
    WATER_SUPPLY(Colour.BLUE),
    POWER_GRID(Colour.YELLOW),
    KNOWLEDGE_TECH(Colour.MAGENTA);
 
    private final Colour colour;

    Field(Colour colour) {
        this.colour = colour;
    }

    public Colour getColour() {
        return colour;
    }
}
