package testngsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AmazonTestBM {
	WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.com");
	}
	
	@Test(priority = 1) 
	public void titleTest() {
		String title = driver.getTitle();
		System.out.println("Page Title is : " + title);
		Assert.assertEquals(title, "Amazon.com. Spend less. Smile more.");
	}

	@Test(priority = 2)
	public void searchExistTest() {
		boolean displayed = driver.findElement(By.id("twotabsearchtextbox")).isDisplayed();
		Assert.assertTrue(displayed);
	}

	@Test(priority = 3)
	public void isHelpExistsTest() {
		boolean displayed = driver.findElement(By.linkText("Help")).isDisplayed();
		Assert.assertTrue(displayed);
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
