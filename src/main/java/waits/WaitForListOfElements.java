package waits;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForListOfElements {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.freshworks.com");

		By footerLinks = By.xpath("//footer//a");

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// An expectation for checking that there is at least one element present on a
		// web page.

//		List<WebElement> footerList = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(footerLinks));

		// An expectation for checking that all elements present on the web page that
		// match the locator are visible.
		// Visibility means that the elements are not only displayed but also have a
		// height and width that is greater than 0.

//		List<WebElement> footerLinkList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(footerLinks));
		
		List<WebElement> footerList = waitForAllElementsPresence(footerLinks, 5);
		System.out.println(footerList.size());
		
		List<WebElement> footerLinkList = waitForAllElementsVisible(footerLinks, 5);
		System.out.println(footerLinkList.size());

	}
	//if one element present on the web page will return the list of elements
	public static List<WebElement> waitForAllElementsPresence(By locator,int timeOut) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	}

	//will check for all element visibility on page and then return the list of elements
	public static List<WebElement> waitForAllElementsVisible(By locator,int timeOut) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}

}
