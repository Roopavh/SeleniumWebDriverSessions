package popups;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class C_6_BrowserMultipleWindowHandling_1way {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/30-day-free-trial");

		String parentWindowID = driver.getWindowHandle();// persisting the parent window ID


//		driver.findElement(By.xpath("//img[@alt='facebook']")).click();
//		driver.findElement(By.xpath("//img[@alt='linkedin']")).click();
//		driver.findElement(By.xpath("//img[@alt='youtube']")).click();

//		WebElement fb_ele = driver.findElement(By.xpath("//img[@alt='facebook']"));
//		WebElement li_ele = driver.findElement(By.xpath("//img[@alt='linkedin']"));
//		WebElement yt_ele = driver.findElement(By.xpath("//img[@alt='youtube']"));
//		
//		new Actions(driver).scrollToElement(fb_ele).click(fb_ele).build().perform();
//		new Actions(driver).scrollToElement(li_ele).click(li_ele).build().perform();
//		new Actions(driver).scrollToElement(yt_ele).click(yt_ele).build().perform();
//		
		List<WebElement> socialEle = driver.findElements(By.xpath("//div[@class='social-link']//img"));
		for (WebElement e : socialEle) {
			Actions act=new Actions(driver);
			act.scrollToElement(e).click(e).perform();
		}

		
		// fetch the windows IDs
//		Set<String> handles = driver.getWindowHandles();
//		Iterator<String> it = handles.iterator();
//
//		while (it.hasNext()) {
//			String windowID = it.next();
//			
//
//			if (!windowID.equals(parentWindowID)) {
//				driver.switchTo().window(windowID);
//				System.out.println(driver.getTitle());
//				Thread.sleep(1500);
//				driver.close();
//
//			}
//		}
		
		for(String windowID :driver.getWindowHandles()) {
			if(!windowID.equals(parentWindowID)) {
				driver.switchTo().window(windowID);
				System.out.println(driver.getTitle());
				driver.close();
			}
		}
		
		
		//switching back the driver to parent window
		
		driver.switchTo().window(parentWindowID);
		System.out.println("Parent window id: "+ driver.getTitle());

	}

}
