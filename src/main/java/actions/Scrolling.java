package actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
//		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.get("https://www.orangehrm.com/");
		Actions act = new Actions(driver);

		// this is used for only partial scrolling(single press pgUp/pgDn)
		
//		act.sendKeys(Keys.PAGE_DOWN).perform();
//		Thread.sleep(2000);
//		act.sendKeys(Keys.PAGE_UP).perform();
//		
//		
//		//move to the Bottom/Top of the page
//		act.sendKeys(Keys.CONTROL).sendKeys(Keys.END).perform();
//		Thread.sleep(2000);
//		act.sendKeys(Keys.CONTROL).sendKeys(Keys.HOME).perform();

		// scroll to the specific element
		
//		act.scrollToElement(driver.findElement(By.linkText("OpenCart")))
//				.pause(200)
//					.click(driver.findElement(By.linkText("OpenCart"))).build().perform();

		act.scrollToElement(driver.findElement(By.linkText("Site Map")))
				.pause(200)
					.click(driver.findElement(By.linkText("Site Map"))).build().perform();
	}

}
