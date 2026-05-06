package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayedEnabledSelected {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
		
		//Disabled
		
		WebElement password=driver.findElement(By.id("passs"));
		boolean f1=password.isDisplayed();
		System.out.println(f1);//true
		
		boolean f2=password.isEnabled();
		System.out.println(f2);//false
		
		driver.navigate().to("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		WebElement pPolicyBox=driver.findElement(By.name("agree"));
		
		System.out.println(pPolicyBox.isSelected());//false
		
		pPolicyBox.click();
		
		System.out.println(pPolicyBox.isSelected());//true
	}

}
