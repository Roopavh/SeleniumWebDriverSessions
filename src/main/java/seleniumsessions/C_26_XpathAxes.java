package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class C_26_XpathAxes {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(4000);

//		driver.findElement(By.xpath("//a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']"))
//				.click();
//		driver.findElement(
//				By.xpath("//a[text()='Jordan.Mathews']/parent::td/preceding-sibling::td/input[@type='checkbox']"))
//				.click();

		selectUser("Joe.Root");
		List<String> userDetails = getUserDetails("Joe.Root");
		System.out.println(userDetails.size());

		if(userDetails.contains("Enabled")) {
			System.out.println("PASS");
		}else {
			System.out.println("Fail");
		}
	}

	public static List<String> getUserDetails(String userName) {
		List<WebElement> colData = driver
				.findElements(By.xpath("//a[text()='" + userName + "']/parent::td/following-sibling::td"));
		List<String> colDataList = new ArrayList<String>();
		for (WebElement e : colData) {
			String text = e.getText();
			colDataList.add(text);
			System.out.println(text);
		}
		return colDataList;
	}

	public static void selectUser(String userName) {
		driver.findElement(
				By.xpath("//a[text()='" + userName + "']/parent::td/preceding-sibling::td/input[@type='checkbox']"))
				.click();
	}
}