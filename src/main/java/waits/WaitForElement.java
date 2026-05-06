package waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForElement {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		// Explicitly wait: Explicitly wait will be applied to the specific webElement

		// Wait(I)-until();<--implements FluentWait(C): until(){} +other methods
		// <-- extends WebDriverWait(C):no methods

		By email = By.id("input-email9");
		By password = By.id("input-password");
		By loginButton = By.cssSelector("input.btn.btn-primary");

		/**
		 * presenceOfElementLocated(By locator) An expectation for checking that an
		 * element is present on the DOM of a page. This does not necessarily mean that
		 * the element is visible.
		 */

		// applying wait only on the specific element
		// After timeout still element not found will through the-
		// org.openqa.selenium.TimeoutException: Expected condition failed: waiting for
		// presence of element
		// org.openqa.selenium.NoSuchElementException: no such element

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		WebElement email_ele = wait.until(ExpectedConditions.presenceOfElementLocated(email));
//
//		email_ele.sendKeys("test@gmail.com");
//		// driver.findElement(email).sendKeys("test@gmail.com");//normal way with out
//		// wait->immediately throw the exception
//		driver.findElement(password).sendKeys("Test@123");
//		driver.findElement(loginButton).click();
		
		waitForElementPresence(email, 10).sendKeys("test@gmail.com");;//with wait
	//	getElement(email).sendKeys("test@gmail.com");//without wait
		getElement(password).sendKeys("test@123");
		getElement(loginButton).click();

	}

	// until() method will change its behavior -> wait for webElement on the basis
	// of by locator and then it will give webElement after wait
	
	public static WebElement waitForElementPresence(By locator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);

	}

}
