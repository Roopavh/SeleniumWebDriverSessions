package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class QuitVsClose {

	public static void main(String[] args) {

		// Session ID will be created when we launch the driver, same session id will be
		// used until we close the browser

		WebDriver driver = new ChromeDriver();// session id will be created

		driver.get("https://www.google.com");// request will be sent to driver server with same session id

		System.out.println(driver.getTitle());

		// driver.quit();//Session id will become null

		driver.close(); // session id will be become invalid

		// Once the browser is closed if we are,
		// Trying send request to chrome server after quitting the browser, will get
		// below exception

		// Session ID is null-> for quit() method
		// org.openqa.selenium.NoSuchSessionException: Session ID is null. Using
		// WebDriver after calling quit()?

		// Session ID is invalid-> for close() method
		// org.openqa.selenium.NoSuchSessionException: invalid session id

		System.out.println(driver.getTitle());

	}

}
