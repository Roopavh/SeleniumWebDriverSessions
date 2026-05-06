package actions;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class TabSequenceAccesibilityTesting_SearchFun {
	static WebDriver driver;
	public static void main(String[] args) {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.com/");
		
//		Actions act=new Actions(driver);
//		
//		act.sendKeys(Keys.TAB)
//		.pause(500)
//		.sendKeys(Keys.TAB)
//		.pause(500)
//		.sendKeys(Keys.TAB)
//		.pause(500)
//		.sendKeys(Keys.TAB)
//		.pause(500)
//		.sendKeys(" Mac book laptops")
//		.pause(500)
//		.sendKeys(Keys.ENTER)
//		.build()
//		.perform();
//		
		performAction(createAmazonSearch(" Kids story book"));
		
		
	}
	public static Action createAmazonSearch(String value) {
    Actions act=new Actions(driver);
		
    return
		act.sendKeys(Keys.TAB)
		.pause(500)
		.sendKeys(Keys.TAB)
		.pause(500)
		.sendKeys(Keys.TAB)
		.pause(500)
		.sendKeys(Keys.TAB)
		.pause(500)
		.sendKeys(value)
		.pause(500)
		.sendKeys(Keys.ENTER)
		.build();
		
	}
	
	public static void performAction(Action action) {
		action.perform();
	}

}
