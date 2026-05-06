package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextInputValue {
public static void main(String[] args) {
	
	//to get value user have entered in the input field
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	
	WebElement fname=driver.findElement(By.id("input-firstname"));
//	String fnameInputText=fname.getText();// it will give nothing
//	System.out.println(fnameInputText);
	fname.sendKeys("R@gmail.com");
	
	String fnameInputText=fname.getDomProperty("value");
	System.out.println(fnameInputText);
}

}
