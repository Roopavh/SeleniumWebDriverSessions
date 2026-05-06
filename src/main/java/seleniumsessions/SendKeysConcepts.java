package seleniumsessions;

import java.awt.RenderingHints.Key;
import java.util.Locale.LanguageRange;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysConcepts {

	public static void main(String[] args) {

		// sendKeys accepts CharacterSequense... value as well

		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		WebElement firstName = driver.findElement(By.id("input-firstname"));
		WebElement lastName = driver.findElement(By.id("input-lastname"));

		String fname = "Automation";
		String lname = "Testing";
		StringBuffer sbf = new StringBuffer("Automation testing");
		StringBuilder sb = new StringBuilder("Testing");

		// sendKeys accepts comma separated CharacterSequense... value as well(Not only
		// String)
		firstName.sendKeys(fname, " ", lname, " ", sb, " ", sbf);

		// sendKeys will not except null value-IllegalArgumentException: Keys to send
		// should be a not null CharSequence
		lastName.sendKeys(null);

	}

}
