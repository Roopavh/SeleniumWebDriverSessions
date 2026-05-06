package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorConcepts {
	public static WebDriver driver;

	public static void main(String[] args) {

		/**
		 * ----- Locators----- Attribute based--> id, name, className special type-->
		 * xpath, cssSelector Link based--> linkText, partialLinkText Tag name based-->
		 * tagName
		 */

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		// 1. id()-->attribute based-Generally unique-I
		driver.findElement(By.id("input-firstname")).sendKeys("Roopa");

		// 2. name()-->attribute based-can be duplicate-II
		driver.findElement(By.name("lastname")).sendKeys("Testing");

		// 3. className()-->Attribute based-can be duplicate(most of the
		// time)-III(Should be unique)
		// search by using .className-->count
		// driver.findElement(By.className("form-control")).sendKeys("roopavh.koppal@gmail.com");//1
		// of 7 .form-control
		// driver.findElement(By.className("img-responsive")).click();//1 of 1
		// .img-responsive

		// 4. xpath()-is not attribute-address of the element in the DOM
		driver.findElement(By.xpath("//*[@id=\"input-email\"]")).sendKeys("roopavh.koppal@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"input-telephone\"]")).sendKeys("9999999999");

		// 5. cssSelector()-is not attribute
		driver.findElement(By.cssSelector("#input-password")).sendKeys("roopa@123");
		driver.findElement(By.cssSelector("#input-confirm")).sendKeys("roopa@123");

		// 6. linkText()--only for links
		// html tag <a>
		driver.findElement(By.linkText("Login")).click();
		// driver.findElement(By.linkText("Forgotten Password")).click();

		// 7. partialLinkText()--only for links
		// driver.findElement(By.partialLinkText("Forgotten")).click();

		// 8. tagName()
//		String header=driver.findElement(By.tagName("h2")).getText();
//		System.out.println(header);

		By header = By.tagName("h2");
		String actHeader = doElementGetText(header);
		if (actHeader.equals("New customer")) {
			System.out.println("Header is correct - pass");
		}

	}

	public static String doElementGetText(By locator) {
		String eleText = getElement(locator).getText();
		System.out.println("Element text is : " + eleText);
		return eleText;
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
