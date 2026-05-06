package paginationandcalender;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingPagination_2 {
	static WebDriver driver;
	static Actions act;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(3000);
		act = new Actions(driver);

		List<String> expCountryList = Arrays.asList("Denmark","Russia");
		By countries = By.xpath("//td[@class='column-5']");

		
		while(true) {
			if (driver.findElements(countries).size()>0) {
				selectDiffCountries(countries, expCountryList);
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

	}

	public static void selectDiffCountries(By locator, List<String> expeCountriesList) {
		List<WebElement> contries_list = driver.findElements(locator);
		for (WebElement e : contries_list) {
			String countryName = e.getText().trim();

			if (expeCountriesList.contains(countryName)) {
//				WebElement checkbox = driver.findElement(
//						By.xpath("//td[text()='" + countryName + "']/preceding-sibling::td/input[@type='checkbox']"));
				List<WebElement> checkbox = driver.findElements(
						By.xpath("//td[text()='" + countryName + "']/preceding-sibling::td/input[@type='checkbox']"));

				for (WebElement e1 : checkbox) {
					if (!e1.isSelected()) {
						act.scrollToElement(e1).click(e1).perform();
						System.out.println("Selected country: " + countryName);

					}
				}

			}

		}
	}
}
