package waits;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForWindows {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.manage().window().fullscreen();

		driver.get("https://www.orangehrm.com/30-day-free-trial");

		WebElement fb_ele = driver.findElement(By.xpath("//img[@alt='facebook']"));

		Actions act = new Actions(driver);
		act.scrollToElement(fb_ele).click(fb_ele).perform();

		// wait for Number of windows to be loaded
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.numberOfWindowsToBe(2));

		if(waitForWindow(2, 10)) {
			// fetching window IDs
			Set<String> handles = driver.getWindowHandles();
			Iterator<String> it = handles.iterator();

			String parentWindow = it.next();
			String childWindow = it.next();

			driver.switchTo().window(childWindow);
			wait.until(ExpectedConditions.titleContains("Facebook"));
			System.out.println("Child window title : " + driver.getTitle());
			driver.close();

			// switching back to parent window
			driver.switchTo().window(parentWindow);
			System.out.println("Parent window title : " + driver.getTitle());

		}
		
	}
	
	public static boolean waitForWindow(int expectedNoOfWindowsToBe, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		try {
			return wait.until(ExpectedConditions.numberOfWindowsToBe(expectedNoOfWindowsToBe));

		} catch (Exception e) {
			System.out.println("expectedNoOfWindowsToBe not correct");
			return false;
		}
	}

}
