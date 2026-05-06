package actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class TabSequenceRegFormAccessibityTesting {

	public static void main(String[] args) {

	WebDriver driver=new ChromeDriver();
	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	
	WebElement firstname=driver.findElement(By.id("input-firstname"));

	Actions act=new Actions(driver);
	
	
	Action regFormAction = act.sendKeys(firstname, "Roopa")
	.pause(500)
	.sendKeys(Keys.TAB)
	.sendKeys("Test")
	.pause(500)
	.sendKeys(Keys.TAB)
	.sendKeys("Test123@gmail.com")
	.pause(500)
	.sendKeys(Keys.TAB)
	.sendKeys("9191919191")
	.pause(500)
	.sendKeys(Keys.TAB)
	.sendKeys("Test@123")
	.pause(500)
	.sendKeys(Keys.TAB)
	.sendKeys("Test@123")
	.pause(500)
	.sendKeys(Keys.TAB)
	.pause(500)
	.sendKeys(Keys.TAB)
	.pause(500)
	.sendKeys(Keys.TAB)
	.pause(500)
	.sendKeys(Keys.SPACE)
	.pause(500)
	.sendKeys(Keys.TAB)
	.pause(500)
	.sendKeys(Keys.ENTER)
	.build();
	
	performAction(regFormAction);

	}

	public static void performAction(Action action) {
		action.perform();
		
}
}