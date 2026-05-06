package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalImages {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");

		By images = By.tagName("img");

		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.getElementListCount(images);

		List<WebElement> imgList = eleUtil.getElements(images);

		for (WebElement e : imgList) {
			String srcValue = e.getDomAttribute("src");
			String altValue = e.getDomAttribute("alt");
			System.out.println(altValue + " : " + srcValue);
		}

	}

}
