package waits;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForURL {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/30-day-free-trial");
		
		driver.findElement(By.xpath("(//button[text()='Book a Free Demo'])[1]")).click();
		waitForURLContains("book-a-free-demo", 10);
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.urlContains("60-day-free-tria"));
//		System.out.println(driver.getCurrentUrl());

//		String fraction_Url = waitForURLContains("30-day-free-trial", 10);
//		System.out.println(fraction_Url);
		
		System.out.println(waitForURLToBe("https://www.orangehrm.com/30-day-free-trial", 10));
		
	}

	public static String waitForURLContains(String fractionURL, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		try {
			wait.until(ExpectedConditions.urlContains(fractionURL));
			return driver.getCurrentUrl();

		} catch (TimeoutException e) {
			return null;
		}
	}
	
	public static  String waitForURLToBe(String URL,int timeOut) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		try {
			wait.until(ExpectedConditions.urlToBe(URL));
			return driver.getCurrentUrl();

			
		} catch (TimeoutException e) {
			return null;
		}
	}

}
