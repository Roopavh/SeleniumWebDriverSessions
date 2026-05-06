package popups;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class C_7_BrowserMultipleWindowsHandling_2way {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/30-day-free-trial");

		String parentWindowID = driver.getWindowHandle();
		
		List<WebElement> socialEle = driver.findElements(By.xpath("//div[@class='social-link']//img"));
		
		for (WebElement e : socialEle) {
			Actions act=new Actions(driver);
			act.scrollToElement(e).click(e).perform();
			
			Set<String> handles = driver.getWindowHandles();
			Iterator<String> it = handles.iterator();
	
			while (it.hasNext()) {
				String windowID = it.next();
			
				if (!windowID.equals(parentWindowID)) {  
					driver.switchTo().window(windowID);
					System.out.println(driver.getTitle());
					Thread.sleep(1500);
					driver.close();
	
				}
			}
			driver.switchTo().window(parentWindowID);
		}
	}

}
