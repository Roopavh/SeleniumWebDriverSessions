package popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C_3_OSFIleUploadPopupHandling {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://practice.expandtesting.com/upload");
		
		//html tag should contain the attribute type="file"
		
		driver.findElement(By.id("fileInput")).sendKeys("/Users/roopad/Downloads/PMO-3395 - Sheet1.csv");
	}

}
