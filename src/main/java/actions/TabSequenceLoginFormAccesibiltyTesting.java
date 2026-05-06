package actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class TabSequenceLoginFormAccesibiltyTesting {
	
	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	
	
		performAction(loginAction("test@gmai.com", "test@123"));
	}
	
	public static Action loginAction(String email, String pwd) {
		
		WebElement email_id=driver.findElement(By.id("input-email"));
		
		Actions act=new Actions(driver);
		
	
		return	
		act.sendKeys(email_id, email)
				.pause(500)
				.sendKeys(Keys.TAB)
				.sendKeys(pwd)
				.pause(500)
				.sendKeys(Keys.TAB)
				.pause(500)
				.sendKeys(Keys.TAB)
				.pause(500)
				.sendKeys(Keys.ENTER)
				.build();
	}

	public static void performAction(Action action) {
		action.perform();
	}
}
