/**
 * 
 */
package wasteland;

/**
 * Enum class for colours to be used
 * @author Thomas
 * @author James
 */
public enum Colour {
	RESET("\u001B[0m"), RED("\u001B[31m"), GREEN("\u001B[32m"), YELLOW("\u001B[33m"), BLUE("\u001B[36m"),
	MAGENTA("\u001B[35m"), CYAN("\u001B[36m"), WHITE("\u001B[37m"), BOLD("\u001B[1m"), GREY("\u001B[90m");
	private final String code;

	Colour(String code) {
        this.code = code;
    }

	public String getCode() {
		return code;
	}
}
