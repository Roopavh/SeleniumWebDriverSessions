package JSExecuter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptConcepts {

	public static void main(String[] args) throws InterruptedException {
		
		//java+selenium-->JavaScriptExecuter-->Injecting JS code into the browser

		WebDriver driver=new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		
//		//Interface to interface type casting
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		
//		String title = js.executeScript("return document.title;").toString();
//		System.out.println(title);
//		
//		String url=js.executeScript("return document.URL;").toString();
//		System.out.println(url);
		
		JavaScriptUtils js=new JavaScriptUtils(driver);
		
		String title = js.getTitleByJS();
		System.out.println(title);
		
		String url = js.getURLByJS();
		System.out.println(url);
		
//		js.generateJSAlert("You are on the login page");
		
//		driver.navigate().to("https://www.google.com");
//		Thread.sleep(3000);
//		js.navigateToBackpage();
//		Thread.sleep(3000);
//		js.navigateToForwardPage();
//		Thread.sleep(3000);
//		js.refreshBrowserByJS();
		
//		String pageInnerText = js.getPageInnerText();
//		System.out.println(pageInnerText);
		
//		js.scrollPageDown("300");
//		Thread.sleep(3000);
//		js.scrollPageDown();
//		Thread.sleep(3000);
//		js.scrollPageUp();
//		
		Thread.sleep(3000);
		
//		js.scrollToElement(driver.findElement(By.xpath("//h2[text()='Gear up to get fit']")));
		
//		js.zoomChromeEdgeFirefox("200");
		
		
		WebElement firstname=driver.findElement(By.id("input-firstname"));
		WebElement lastname=driver.findElement(By.id("input-lastname"));
		
		js.drawBorder(firstname);
		js.drawBorder(lastname);
		
		js.flash(firstname);
		js.flash(lastname);
		
		
		js.sendKeysWithUsingIdByJS("input-firstname", "Test");

		WebElement policyClick=driver.findElement(By.name("agree"));
		js.clickElementByJS(policyClick);
		

	}

}
