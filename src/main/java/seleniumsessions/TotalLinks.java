package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalLinks {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		By links = By.tagName("a");// Anchor tag

		ElementUtil eleUtil = new ElementUtil(driver);
		int listCount = eleUtil.getElementListCount(links);
		if (listCount > 10) {
			System.out.println("Proper links are present: Pass");
		} else {
			System.out.println("Fail");
		}

		List<String> linksTextList = eleUtil.getElementTextList(links);
		if (linksTextList.contains("Login")) {
			System.out.println("PASS");
		}
	}

}
