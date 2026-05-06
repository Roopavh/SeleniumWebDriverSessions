package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class C_32_SelectDropDownGetAllOptions {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/30-day-free-trial");

		By country = By.id("Form_getForm_Country");
		System.out.println(selectDropDownOption(country, "India"));

	}

	public static boolean selectDropDownOption(By locator, String value) {

		Select select = new Select(driver.findElement(locator));
		List<WebElement> optionsList = select.getOptions();
		System.out.println(optionsList.size());

		boolean flag = false;

		for (WebElement e : optionsList) {
			String text = e.getText();
			System.out.println(text);
			if (text.equals(value)) {
				e.click();
				flag = true;
				break;
			}
		}
		if (flag) {
			System.out.println(value + " is selected");
			return true;
		} else {
			System.out.println(value + " is not selected");
			return false;
		}
	}

}
