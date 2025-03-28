package monopolyFour.src.wasteland;

public class LoadingAnimation implements Runnable {
	private volatile boolean running = true; // Flag to stop animation

	public void stop() {
		running = false; // Method to stop animation
	}

	@Override
	public void run() {
		String baseText = "Loading";
		int i = 0;
 
		while (running) {
			System.out.print("\r" + baseText + " " + ".".repeat(i % 4)); // Overwrite same line
			i++;
			try {
				Thread.sleep(500); // Animation delay
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}
}
