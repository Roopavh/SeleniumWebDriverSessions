package seleniumsessions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class LaunchBrowser {
	public static void main(String[] args) {
		
		//launch driver
	//	ChromeDriver driver=new ChromeDriver();
	//	FirefoxDriver driver=new FirefoxDriver();
	//	EdgeDriver driver=new EdgeDriver();
	SafariDriver driver=new SafariDriver();

		
		//Enter url
		driver.get("https://www.google.com");
		
		//get the title
		String actualTitle=driver.getTitle();
		System.out.println("Page title: "+actualTitle);
		
		//breakpoint/validation/assertion
		if(actualTitle.equals("Google")) {
			System.out.println("Title is correct: Pass");
		}else {
			System.out.println("Title is not correct: Fail");
		}
		
	    //Automation steps+checkpoint==> Automation Testing
		
		//close the browser
		driver.quit();
	}
	
}
