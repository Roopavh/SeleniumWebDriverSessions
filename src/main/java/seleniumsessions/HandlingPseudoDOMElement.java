package seleniumsessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingPseudoDOMElement {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String script_content="return window.getComputedStyle(document.querySelector(\"label[for='input-firstname']\"),'::before').getPropertyValue('content')";
		String script_color="return window.getComputedStyle(document.querySelector(\"label[for='input-firstname']\"),'::before').getPropertyValue('color')";

		JavascriptExecutor js=(JavascriptExecutor)driver;
		String content = js.executeScript(script_content).toString();
		System.out.println(content);
		
		if(content.contains("*")) {
			System.out.println("This is mandatory field");
		}
		
		String color = js.executeScript(script_color).toString();
		System.out.println(color);

	}

}
