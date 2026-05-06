package popups;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class C_5_BrowserWindowPopupHandling {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/30-day-free-trial");

		Actions act = new Actions(driver);
		
		act.scrollToElement(driver.findElement(By.linkText("About Us"))).pause(200)
				.click(driver.findElement(By.linkText("About Us"))).build().perform();
		
		//1 step: fetch windows IDs
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();

		String parentWindowID = it.next();
		System.out.println("Parent window ID " + parentWindowID);

		String childWindowID = it.next();
		System.out.println("Child window ID " + childWindowID);
		
		//2 step: Switching between the parent and child windows
		driver.switchTo().window(childWindowID);//driver is on the child window
		System.out.println("Child window Title "+driver.getTitle());
		
		Thread.sleep(4000);
		
		//3 step: close the child window
		driver.close();
		
		//4 step: driver will be lost 
		
		//5 step: switching back the driver to parent window
		
		driver.switchTo().window(parentWindowID);
		System.out.println("Parent window Title "+driver.getTitle());
	}

}
