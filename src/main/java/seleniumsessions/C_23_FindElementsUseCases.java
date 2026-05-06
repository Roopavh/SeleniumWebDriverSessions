package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class C_23_FindElementsUseCases {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		// In findElement->If element is present will give-NoSuchElementException: no
		// such element
		// WebElement email= driver.findElement(By.id("input-email11"));

		// In findElements->If element is present will give-empty list []-will not throw
		// any exception

//		List<WebElement> eleList = driver.findElements(By.id("input-email11"));
//		System.out.println(eleList);// empty list []
//		System.out.println(eleList.size());//size is 0

		By email = By.id("input-email");
		System.out.println(checkElementDisplayed(email));
		
		By forgotPass=By.linkText("Forgotten Password");
		System.out.println(checkElementDisplayed(forgotPass, 2));

	}

	public static boolean checkElementDisplayed(By locator) {
		if (getElements(locator).size() == 1) {
			System.out.println("Element " + locator + " displayed on the page only one time");
			return true;
		}
		return false;
	}
	
	public static boolean checkElementDisplayed(By locator, int excEleCount) {
		if (getElements(locator).size() == excEleCount) { 
			System.out.println("Element " + locator + " displayed on the page "+excEleCount +" time");
			return true;
		}
		return false;
	}

	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

}
