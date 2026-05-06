package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class C_24_GoogleLangLinks {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		By langLinks = By.xpath("//div[@id='SIvCob']/a");
		clickElement(langLinks, "ಕನ್ನಡ");

	}

	public static void clickElement(By locator, String value) {
		List<WebElement> eleList = getElements(locator);

		System.out.println("Total number of elements " + eleList.size());

		for (WebElement e : eleList) {
			String text = e.getText();
			System.out.println(text);
			if (text.equals(value)) {
				e.click();
				break;
			}

		}
	}

	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}
}
