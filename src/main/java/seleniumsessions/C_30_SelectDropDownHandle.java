package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class C_30_SelectDropDownHandle {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");

		By day = By.id("day");
		By month = By.id("month");
		By year = By.id("year");

//		WebElement dayEle=driver.findElement(day);
//		WebElement monthEle=driver.findElement(month);
//		WebElement yearEle=driver.findElement(year);
//				
//		Select select1=new Select(dayEle);	
//		select1.selectByIndex(9);
//		
//		Select select2=new Select(monthEle);
//		select2.selectByVisibleText("Aug");
//		
//		Select select3=new Select(yearEle);
//		select3.selectByValue("2023");

		doSelectDropDownByIndex(day, 9);
		doSelectDropDownByVisibleText(month, "Aug");
		doSelectDropDownByValue(year, "2023");
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

	public static boolean doSelectDropDownByIndex(By locator, int index) {
		Select select = new Select(getElement(locator));

		try {
			select.selectByIndex(index);
			return true;

		} catch (NoSuchElementException e) {
			System.out.println(index + " is not present in the dropdown");
			return false;
		}
	}

	public static boolean doSelectDropDownByVisibleText(By locator, String visibleText) {
		Select select = new Select(getElement(locator));
		try {
			select.selectByVisibleText(visibleText);
			return true;

		} catch (NoSuchElementException e) {
			System.out.println(visibleText + " is not present in the dropdown");
			return false;
		}
	}
	

	public static boolean doSelectDropDownByValue(By locator, String value) {
		Select select = new Select(getElement(locator));
		try {
			select.selectByValue(value);
			return true;

		} catch (NoSuchElementException e) {
			System.out.println(value + " is not present in the dropdown");
			return false;
		}
		
	}
}
