package seleniumsessions;

import java.net.Authenticator.RequestorType;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalMenuList {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		By menuList = By.className("list-group-item");

		// validations

		if (getElementListCount(menuList) == 13) {
			System.out.println("Menu list count is correct : PASS");
		} else {
			System.out.println("Menu list count is not correct : FAIL");
		}

		List<String> actTextList = getElementTextList(menuList);
		if (actTextList.contains("My Account")) {
			System.out.println("PASS");
		}
	}

	public static List<String> getElementTextList(By locator) {
		List<WebElement> eleList = getElements(locator);
		List<String> eleTextList = new ArrayList<String>();
		for (WebElement e : eleList) {
			String text = e.getText();
			if (text.length() != 0) {
				System.out.println(text);
				eleTextList.add(text);
			}
		}
		return eleTextList;
	}

	public static int getElementListCount(By locator) {
		int eleCount = getElements(locator).size();
		return eleCount;
	}

	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

}
