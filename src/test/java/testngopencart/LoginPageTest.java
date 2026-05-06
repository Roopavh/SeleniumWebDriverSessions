package testngopencart;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

	public boolean doLogin(String username, String password) {

		driver.findElement(By.id("input-email")).clear();
		driver.findElement(By.id("input-email")).sendKeys(username);

		driver.findElement(By.id("input-password")).clear();
		driver.findElement(By.id("input-password")).sendKeys(password);

		driver.findElement(By.xpath("//input[@value='Login']")).click();

		String myAccount = driver.findElement(By.linkText("Account")).getText();
		if (myAccount.contains("No match for E-Mail Address and/or Password.")) {
			System.out.println("Unable to login " + myAccount);
			return false;
		}
		return true;
	}
	
	public boolean forgotPassword(String email) {
		driver.findElement(By.linkText("Forgotten Password")).click();
		driver.findElement(By.id("input-email")).sendKeys(email);
		driver.findElement(By.cssSelector(".btn.btn-primary")).click();
		
		String confLinkSuccessMsg = driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText();
		if(confLinkSuccessMsg.contains("confirmation link has been sent")) {
			return true;
		}
		return false;
	}

	@DataProvider
	public Object[][] getValidData() {
		return new Object[][] { { "roopavh.koppal@gmail.com", "test123" } };
	}

	@Test(dataProvider = "getValidData")
	public void loginWithValidCredTest(String email, String password) {
		assertTrue(doLogin(email, password));
	}
	
	@DataProvider
	public Object[][] getEmailforForgotPass() {
		return new Object[][] {
			{"roopavh.koppal@gmail.com"},
		};
	}
	@Test(dataProvider = "getEmailforForgotPass")
	public void forgotPasswordTest(String email) {
		assertTrue(forgotPassword(email));
	}

}
