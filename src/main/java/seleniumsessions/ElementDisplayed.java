package seleniumsessions;
import org.openqa.selenium.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementDisplayed {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

//		WebElement firstname=driver.findElement(By.id("input-firstname11"));//NoSuchElementException: no such element
//		boolean b1=firstname.isDisplayed();
//		System.out.println(b1);

		// If element itself not correct/not present, will reach isDisplayed method
		// only-NoSuchElementException: no such element
//		boolean b1 = driver.findElement(By.id("input-firstname11")).isDisplayed();
//		System.out.println(b1);

		By fn = By.id("input-roopa");

		if (isElementDisplayed(fn)) {
			System.out.println("Element is present- pass ");
		} else {
			System.out.println("Element is not present- fail");
		}

	}

	public static boolean isElementDisplayed(By locator) {
		try {
			return getElement(locator).isDisplayed();
		} catch (NoSuchElementException e) {
			System.out.println("Element is not present on the page " + locator);
			return false;
		}

	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
}
