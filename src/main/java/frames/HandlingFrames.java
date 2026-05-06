package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrames {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.londonfreelance.org/courses/frames/index.html");

		// finding the total number of frames on page
		int frameCount = driver.findElements(By.tagName("frame")).size();
		System.out.println(frameCount);

		// switching driver from page to frame
//		driver.switchTo().frame(2);//frame by index
//		driver.switchTo().frame("main");//frame by name or ID
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='top.html']")));//frame by web element

		// finding the elements on frame
		String header=driver.findElement(By.tagName("h2")).getText();
		System.out.println(header);

	}

}
