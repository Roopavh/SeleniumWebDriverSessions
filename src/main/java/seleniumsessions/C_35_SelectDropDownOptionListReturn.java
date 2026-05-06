package seleniumsessions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class C_35_SelectDropDownOptionListReturn {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");

		By day = By.id("day");
		By month = By.id("month");
		By year = By.id("year");

		// Validation/checkpoint
		List<String> actualOptionsList = getSelectDropDownOptionsList(month);
		System.out.println(actualOptionsList);
		
		List<String> excOptionsList = Arrays.asList("Jan", "Dec");
		System.out.println(excOptionsList);

		if (actualOptionsList.containsAll(excOptionsList)) {
			System.out.println("PASS");
		} else {
			System.out.println("FAIL");
		}
		
		System.out.println(getSelectDropDownOptionsList(month, Arrays.asList("Aug","Nov","Oct")));

	}

	// Method overloading

	public static List<String> getSelectDropDownOptionsList(By locator) {

		Select select = new Select(driver.findElement(locator));
		List<WebElement> optionsList = select.getOptions();
		List<String> optionsValList = new ArrayList<String>();
		for (WebElement e : optionsList) {
			String text = e.getText();
			optionsValList.add(text);
		}
		return optionsValList;
	}

	public static boolean getSelectDropDownOptionsList(By locator, List<String> excOptionsList) {

		Select select = new Select(driver.findElement(locator));
		List<WebElement> optionsList = select.getOptions();
		List<String> optionsValList = new ArrayList<String>();
		for (WebElement e : optionsList) {
			String text = e.getText();
			optionsValList.add(text);
		}
		if (optionsValList.containsAll(excOptionsList)) {
			return true;
		} else {
			return false;
		}
	}

}
