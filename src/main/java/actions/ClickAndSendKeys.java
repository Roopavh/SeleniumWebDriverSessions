package actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndSendKeys {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		WebElement fn = driver.findElement(By.id("input-firstname"));
		WebElement policyCheckBox = driver.findElement(By.name("agree"));

		Actions act = new Actions(driver);

		// Equivalent to calling: Actions.click(element).sendKeys(keysToSend)
		act.sendKeys(fn, "Testing").perform();

		// Clicks in the middle of the given element. Equivalent to:
		// Actions.moveToElement(onElement).click()
		act.click(policyCheckBox).perform();
	}

	public static void doActionsSendKeys(By locator, String value) {
		Actions act = new Actions(driver);
		act.sendKeys(getElement(locator), value).perform();
	}

	public static void doActionsClick(By locator) {
		Actions act = new Actions(driver);
		act.click(getElement(locator)).perform();

	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
}
