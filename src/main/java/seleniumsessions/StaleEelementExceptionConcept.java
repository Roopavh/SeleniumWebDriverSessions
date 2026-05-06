package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleEelementExceptionConcept {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		//The StaleElementReferenceException in Selenium occurs 
		//when you try to interact with a web element id that is no longer valid
		
		//This exception occurs when refresh and navigations
		
		//Can be handled using using
		//1. Re-initializing the web elements
		//2. Using WebDriverWait
		//3. Leveraging the try-catch block
		//4. Using Page Object Model
		
		
		WebElement firstname=driver.findElement(By.id("input-firstname"));
		firstname.sendKeys("test@gmail.com");
		
		Thread.sleep(2000);
		
		driver.navigate().refresh();
		Thread.sleep(2000);

		
		//interacting with element after after refresh(webelement id no longer valid)
		// org.openqa.selenium.StaleElementReferenceException: stale element reference: stale element not found
	//	firstname.sendKeys("roopa@gmail.com"); 
		
		//re-initializing the element to handle exception
		firstname=driver.findElement(By.id("input-firstname"));
		firstname.sendKeys("roopa@gmail.com");
		



	}

}
