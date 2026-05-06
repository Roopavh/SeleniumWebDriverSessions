package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcepts {
	static WebDriver driver;
	public static void main(String[] args) {
		driver=new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//create WebElement(FE)+perform action(click, sendKeys, isDisplayed, getText... )
		
		//1. 
//		driver.findElement(By.id("input-email")).sendKeys("roopavh.koppal@gmail.com");
//		driver.findElement(By.id("input-password")).sendKeys("roopavh");
		
		//2.->Every time sending request to the server-unnecessarily hitting the driver
//		WebElement email=driver.findElement(By.id("input-email"));
//		WebElement password=driver.findElement(By.id("input-password"));
//		
//		email.sendKeys("roopavh.koppal@gmail.com");
//		password.sendKeys("roopavh");
		
		
		//3. By locator-creating webelement without hitting the driver unnecessarily
//		By emailField=By.id("input-email");
//		By pwdField=By.id("input-password");
//		
//		WebElement email=driver.findElement(emailField);
//		WebElement password=driver.findElement(pwdField);
//		
//		email.sendKeys("roopavh.koppal@gmail.com");
//		password.sendKeys("roopa");
//		
		//4. By locator + generic function to get the element
//		By emailField=By.id("input-email");
//		By pwdField=By.id("input-password");
//		getElement(emailField).sendKeys("roopa.vh@gmail.com");
//		getElement(pwdField).sendKeys("roopa");
//		
		//5. By locator + generic functions to get the element and perform action 
//		By emailField=By.id("input-email");
//		By pwdField=By.id("input-password");
//		
//		doSendKeys(emailField, "roopa.vh@gmail.com");
//		doSendKeys(pwdField,"roopa");
		
		//6. By locator+ generic functions in other element util class 
		By emailField=By.id("input-email");
		By pwdField=By.id("input-password");
		 
		ElementUtil elUtil=new ElementUtil(driver);
		elUtil.doSendKeys(emailField, "roopa.vh@gmail.com");
		elUtil.doSendKeys(pwdField, "roopa");

	}

//	public static WebElement getElement(By locator) {
//		return driver.findElement(locator);
//	}
//	
//	public static void doSendKeys(By locator, String value) {
//		getElement(locator).sendKeys(value);
//	}
}
