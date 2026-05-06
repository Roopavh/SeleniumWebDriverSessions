package waits;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWaitConcept {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		// Implicitly wait-Will be applied at global level-Wait will be applied to all
		// the elements

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Have to override the method if want to change the timeout for other pages
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		//Implicit wait wont work for non webElements: title, URL, alert, windows

	}

}
