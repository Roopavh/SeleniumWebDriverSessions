package waits;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForPageLoading {
	static WebDriver driver;

	public static void main(String[] args) {

		/**
		 * Java script--> document.readyState having 3 statuses 
		 * 1. loading 
		 * 2. interactive
		 * 3. complete
		 * 
		 */

		// Executing the java script with webDriver and fluent waits

		driver = new ChromeDriver();
		driver.get("https://classic.crmpro.com");
		
		if (isPageLoaded(5)) {
			System.out.println("yes page is loaded completly");
		}

	}
	
	public static boolean isPageLoaded(int timeOut) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		String state = wait.until(ExpectedConditions.jsReturnsValue("return document.readyState=='complete'")).toString();
		return 	Boolean.parseBoolean(state);//true
	}

}
