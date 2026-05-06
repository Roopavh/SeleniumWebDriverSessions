package seleniumsessions;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserUtil {

	private WebDriver driver;

	/**
	 * this is used to initialize the driver on the bases of browser name : chrome,
	 * firefox, edge, safari
	 * 
	 * @param browserName
	 * @return the driver
	 */

	// Initializing driver
	public WebDriver initDriver(String browserName) {
		System.out.println("Browser name :" + browserName);

		switch (browserName.trim().toLowerCase()) {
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
			System.out.println("please pass the right browser name..." + browserName);
			throw new BrowserException("------Invalid Browser---------");
		}
		return driver;
	}

	// Launching URL with checkpoint and handling exception
	public void launchURL(String url) {
		nullCheck(url);
		lengthCheck(url);
		httpCheck(url);
		driver.get(url);
	}

	public void launchURL(URL url) {
		String appUrl = String.valueOf(url);
		nullCheck(appUrl);
		lengthCheck(appUrl);
		httpCheck(appUrl);
		driver.navigate().to(url);
	}

	// get Title
	public String pageTitle() {
		String title = driver.getTitle();
		System.out.println("Page title : " + title);
		return title;
	}

	// get page url
	public String getPageURL() {
		String pageUrl = driver.getCurrentUrl();
		System.out.println("Page url is : " + pageUrl);
		return pageUrl;
	}

	// closing browser

	public void closeBrowser() {
		if (driver != null) { // to avoid the null pointer exception hence this is check
			driver.close();
			System.out.println("Browser is closed");
		}
	}

	// quit the browser
	public void quitBrowser() {
		if (driver != null) { // to avoid the null pointer exception hence this is check
			driver.quit();
			System.out.println("Browser is closed");
		}
	}
	
	private void nullCheck(String value) {
		if (value==null) {
			System.out.println("value can not be blank " + value);
			throw new BrowserException("-----null value------");// Custom exception
		}
	}

	private void lengthCheck(String value) {
		if (value.length() == 0) {
			System.out.println("url can not be blank " + value);
			throw new BrowserException("-----Empty url------");// Custom exception
		}
	}

	private void httpCheck(String urlValue) {
		if (urlValue.indexOf("http") != 0) {
			System.out.println("Http is missing in the url..." + urlValue);
			throw new BrowserException("-----http is missing ------");

		}

	}
}
