package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationTest {

	public static void main(String[] args) {

		BrowserUtil brUtil = new BrowserUtil();
		WebDriver driver = brUtil.initDriver("chrome");
		brUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		By firstName = By.id("input-firstname");
		By lastName = By.name("lastname");
		By email = By.xpath("//*[@id=\"input-email\"]");
		By telephone = By.cssSelector("#input-telephone");
		By password = By.name("password");
		By confirmPass = By.id("input-confirm");
		By pPolicy = By.name("agree");
		By continueButton = By.xpath("//*[@id=\"content\"]/form/div/div/input[2]");
		
		

		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.doSendKeys(firstName, "Roopa");
		eleUtil.doSendKeys(lastName, "Test");
		eleUtil.doSendKeys(email, "roopavh.koppal3@gmail.com");
		eleUtil.doSendKeys(telephone, "9591658160");
		eleUtil.doSendKeys(password, "Roopavh");
		eleUtil.doSendKeys(confirmPass, "Roopavh");
		eleUtil.doClick(pPolicy);
		eleUtil.doClick(continueButton);
		
		By accountcreatedPage = By.tagName("h1");
		String accountText = eleUtil.doElementGetText(accountcreatedPage);

		// checkpoint/assertion
		if (accountText.equals("Your Account Has Been Created!")) {
			System.out.println("Your account created successfullly");
		} else {
			System.out.println("Account creation failing");
		}

		if (brUtil.pageTitle().equals("Your Account Has Been Created!")) {
			System.out.println("Page title is correct - pass");
		} else {
			System.out.println("Title is not correct - fail");
		}
		
		
		By logout=By.linkText("Logout");
		eleUtil.doClick(logout);
		
		brUtil.quitBrowser();
	}

}
