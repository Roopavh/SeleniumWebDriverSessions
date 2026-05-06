package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TestLoginPage {
	public static void main(String[] args) {
		BrowserUtil brUtil=new BrowserUtil();
		WebDriver driver=brUtil.initDriver("firefox");
		brUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By emailField=By.id("input-email");
		By pwdField=By.id("input-password");

		
		ElementUtil eleUtil=new ElementUtil(driver);
		eleUtil.doSendKeys(emailField, "roopavh.koppal@gmail.com");
		eleUtil.doSendKeys(pwdField, "Roopavh");

	}

}
