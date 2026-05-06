package testngsessions;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class RegistrationPageDataProviderTest {

	WebDriver driver;

	public boolean doRegister(String fnmane, String lnmae, String email, String phone, String password) {

		driver.findElement(By.id("input-firstname")).clear();
		driver.findElement(By.id("input-firstname")).sendKeys(fnmane);

		driver.findElement(By.id("input-lastname")).clear();
		driver.findElement(By.id("input-lastname")).sendKeys(lnmae);

		driver.findElement(By.id("input-email")).clear();
		driver.findElement(By.id("input-email")).sendKeys(email);

		driver.findElement(By.id("input-telephone")).clear();
		driver.findElement(By.id("input-telephone")).sendKeys(phone);
	
		driver.findElement(By.id("input-password")).clear();
		driver.findElement(By.id("input-password")).sendKeys(password);

		driver.findElement(By.id("input-confirm")).clear();
		driver.findElement(By.id("input-confirm")).sendKeys(password);
		
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.cssSelector(".btn.btn-primary")).click();

		String errorMsg = driver.findElement(By.cssSelector(".alert.alert-danger.alert-dismissible")).getText();
		String successMsg = driver.findElement(By.id("content")).getText();

		if (errorMsg.contains("already registered!")) {
			System.out.println(errorMsg);
			return true;
		}
		if (successMsg.contains("Your Account Has Been Created!")) {
			System.out.println(successMsg);
			return true;
		}
		return false;
	}

	@DataProvider
	public Object[][] getReisterPageData() {
		return new Object[][] {
			{"Roopa","VH", "roopavh.koppal@gmail.com","9591658160","test123"},
//			{"Testf","Testl", "test13@gmail.com","1111111112","test123"},
//			{"Testf","Testl", "test14@gmail.com","1111111113","test123"},
//			{"Testf","Testl", "test15@gmail.com","1111111114","test123"},	
		};
	}
	@Test(dataProvider = "getReisterPageData")
	public void registerPageTest(String fnmane, String lnmae, String email, String phone, String password) {
		 assertTrue(doRegister(fnmane, lnmae, email, phone, password));
	}
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
