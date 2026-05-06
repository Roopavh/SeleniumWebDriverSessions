package popups;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class C_8_BrowserBlankWindowTAb {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		String parentWindowId = driver.getWindowHandle();// persisting parent window id

		// selenium 4.x
		driver.switchTo().newWindow(WindowType.TAB);// Opens new tab
//		driver.switchTo().newWindow(WindowType.WINDOW);// Opens new window

		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		System.out.println(driver.getTitle());
		driver.close();

		//	driver lost	-switching back the driver to parent window
		
		driver.switchTo().window(parentWindowId);
		System.out.println(driver.getTitle());

	}

}
