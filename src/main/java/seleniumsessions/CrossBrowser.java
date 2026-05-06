package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class CrossBrowser {

	 static WebDriver driver;

	public static void main(String[] args) {
		String browser = "CHROME ";
		switch (browser.trim().toLowerCase()) {

		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		default:
			System.out.println("Please pass the right browser " + browser);
			throw new RuntimeException("Invalid Browser");
		}
		driver.get("https://www.google.com");
		
		String actualTitle=driver.getTitle();
		System.out.println("Page title: "+actualTitle);
		
		if (actualTitle.equals("Google")) {
			System.out.println("Title is correct: Pass");
		} else {
			System.out.println("Title is not correct: Fail");

		}
		
		driver.quit();
	}

}
