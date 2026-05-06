package testngsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonTestBT {
	
	WebDriver driver;

	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.amazon.com");
	}

	// Not recommended
	// 1 test--multiple assertions
	// Reporting problem-Can't able to find the failed test cases
	
	@Test
	public void amazonPageTest() {
		
		String title = driver.getTitle();
		System.out.println("Page Title is : " + title);
		Assert.assertEquals(title, "Amazon.com. Spend less. Smile more11.");

		boolean displayed = driver.findElement(By.id("twotabsearchtextbox")).isDisplayed();
		Assert.assertTrue(displayed);

		boolean flag = driver.findElement(By.linkText("Help")).isDisplayed();
		Assert.assertTrue(flag);

	}

	// best practice
	// 1 test--> 1 assertion--Test cases should be independent
	@Test
	public void titleTest() {
		String title = driver.getTitle();
		System.out.println("Page Title is : " + title);
		Assert.assertEquals(title, "Amazon.com. Spend less. Smile more.");
	}

	@Test
	public void searchExistTest() {
		boolean displayed = driver.findElement(By.id("twotabsearchtextbox")).isDisplayed();
		Assert.assertTrue(displayed);
	}

	@Test
	public void isHelpExistsTest() {
		boolean displayed = driver.findElement(By.linkText("Help")).isDisplayed();
		Assert.assertTrue(displayed);
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
