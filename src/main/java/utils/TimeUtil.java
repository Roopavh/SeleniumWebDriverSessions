package utils;

public class TimeUtil {
	
	private static final int SHORT_TIME=5000;
	private static final int MEDIUM_TIME=10000;
	private static final int LONG_TIME=15000;
	private static final int LONGER_TIME=20000;
	
	public static void shortTime() {
		try {
			Thread.sleep(SHORT_TIME);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void mediumTime() {
		try {
			Thread.sleep(MEDIUM_TIME);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void longTime() {
		try {
			Thread.sleep(LONG_TIME);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void longerTime() {
		try {
			Thread.sleep(LONGER_TIME);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	

}
