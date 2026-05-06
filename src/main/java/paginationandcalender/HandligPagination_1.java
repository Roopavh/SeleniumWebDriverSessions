package paginationandcalender;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandligPagination_1{
	static WebDriver driver;
	static Actions act;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		act = new Actions(driver);

		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(5000);
		
		// Multi selection
		while(true) {
			if(driver.findElements(By.xpath("//td[text()='Roopa']")).size() > 0) {
				System.out.println("country is found");
				selectMultipleCountry("Roopa");	
			}
			//pagination logic : click next button
			WebElement next = driver.findElement(By.cssSelector("button.next"));
			if (next.getDomAttribute("class").contains("disabled")) {
				System.out.println("Pagination over...");
				break;
			}
			act.scrollToElement(next).click(next).perform();
			Thread.sleep(500);

		}
		

//		// Single selection
//		while (true) {
//			if (driver.findElements(By.xpath("//td[text()='roopa']")).size() > 0) {
//				System.out.println("Country is found");
//				selectCountry("roopa");
//				break;
//			} else {
//				// pagination logic
//				// click on next button
//				WebElement next = driver.findElement(By.cssSelector("button.next"));
//				if (next.getDomAttribute("class").contains("disabled")) {
//					System.out.println("Pagination over...country is not found");
//					break;
//				}
//				act.scrollToElement(next).click(next).perform();
//				Thread.sleep(500);
//
//			}
//		}
	}
	
	public static void selectCountry(String countryName) {

		WebElement checkbox = driver.findElement(
				By.xpath("//td[text()='" + countryName + "']/preceding-sibling::td/input[@type='checkbox']"));
		act.scrollToElement(checkbox).click(checkbox).perform();

	}
	
	public static void selectMultipleCountry(String countryName) {
		List<WebElement> checkbox = driver.findElements(By.xpath("//td[text()='" + countryName + "']/preceding-sibling::td/input[@type='checkbox']"));
		for (WebElement e : checkbox) {
			act.scrollToElement(e).click(e).perform();
		}
	}

	
}
