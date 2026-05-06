package waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.TimeUtil;

public class WebDriverWaitWithFluentWaitFeaturs {

	static WebDriver driver;

	public static void main(String[] args) {

		// Wait(I):until();<-- implemented by FluentWait(C):until(){}+other methods <---
		// extended by WebDriverWait(C):no methods
		
		//WebDriverWait IS-A FluentWait

		driver = new ChromeDriver();
		driver.get("https://classic.crmpro.com");
		TimeUtil.shortTime();//Thread.sleep util 
		

		By username = By.name("username");
		
		// WebDriver wait with fluent wait for custom polling time and other features
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10),Duration.ofSeconds(2));
		
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));//Default polling time

		
		wait.ignoring(NoSuchElementException.class)
			.ignoring(StaleElementReferenceException.class)
			.withMessage("------Element not found--------");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(username));

						
		
	}
	
}
