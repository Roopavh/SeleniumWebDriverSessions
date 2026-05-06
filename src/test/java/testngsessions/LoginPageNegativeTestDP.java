package testngsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginPageNegativeTestDP {

	WebDriver driver;

	public boolean doLogin(String username, String password){

		driver.findElement(By.id("input-email")).clear();
		driver.findElement(By.id("input-email")).sendKeys(username);

		driver.findElement(By.id("input-password")).clear();
		driver.findElement(By.id("input-password")).sendKeys(password);

		driver.findElement(By.xpath("//input[@value='Login']")).click();

		String errorMsg = driver.findElement(By.cssSelector(".alert.alert-danger.alert-dismissible")).getText();

		if (errorMsg.contains("No match for E-Mail Address and/or Password.")) {
			return true;
		}
		if (errorMsg.contains("Your account has exceeded allowed number of login attempts.")) {
			;
			System.out.println("Your account has exceeded allowed number of login attempts.");
			return true;
		}
		return false;
	}

	@DataProvider
	public Object[][] getLoginNegativeData() {
		return new Object[][] { 
				{ "test@gmail1111111111.com", "test@123" },
				{ "test@gmail.com", "test@456" },
				{ "test11", "" }, 
		};
	}

	@Test(dataProvider = "getLoginNegativeData")
	public void loginPageNegativeTest(String username, String password){
		boolean flag = doLogin(username, password);
		Assert.assertTrue(flag);
	}

	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	}

	@AfterTest
	public void tearDown() {
		// driver.quit();
	}

}
