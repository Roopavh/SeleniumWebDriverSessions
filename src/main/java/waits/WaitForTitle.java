package waits;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForTitle {

	static WebDriver driver;
	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/30-day-free-trial");

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.titleContains("Free Trial"));
//		System.out.println(driver.getTitle());

		
//		String fraction_title = waitForTitleContains("Free Trial", 10);
//		System.out.println("Title is : " +fraction_title);
		
		String title = waitForTitleIs("30-Day Advanced Free Trial | HR Software | HRMS | OrangeHRM", 10);
		System.out.println(title);
		
		
	}
	


	public static  String waitForTitleContains(String fractionTitle, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		try { 
			wait.until(ExpectedConditions.titleContains(fractionTitle));
			return driver.getTitle();
		}
		catch (TimeoutException e) {
			return null;
		}
	}
	
	public static  String waitForTitleIs(String title, int timeOut) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		try {
			wait.until(ExpectedConditions.titleIs(title));
			return driver.getTitle();

		} catch (TimeoutException e) {
			return null;
		}
		
		
	}

}
