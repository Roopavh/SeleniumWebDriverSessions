package actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsSendKeysWithPause {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

//		WebElement fn=driver.findElement(By.id("input-firstname"));
//		
//		Actions act = nea mmw Actions(driver);
//		String value="Automation Testing";
//		char val[] = value.toCharArray();//converting string to character array
		
//		//sendKeys() only accepts string,character sequence(string,SB,SBF), hence converting char to string-A to "A"

//		for (char ch : val) {
//			act.sendKeys(fn, String.valueOf(ch)).pause(200).perform();
//		}

		By firstName = By.id("input-firstname");

		doActionsSendKeysWithPause(firstName, "Roopa", 200);

	}

	public static void doActionsSendKeysWithPause(By locator, String value, long pauseTime) {

		Actions act = new Actions(driver);
		char val[] = value.toCharArray();
		for (char ch : val) {
			act.sendKeys(getElement(locator), String.valueOf(ch)).pause(pauseTime).perform();
		}
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
}
