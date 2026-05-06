package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingIframe {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");

		driver.findElement(By.xpath("//img[@title='Vehicle-Registration-Forms-and-Examples']")).click();

		// switching the driver from page to frame

		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));

		driver.findElement(By.id("RESULT_TextField-1")).sendKeys("Title");
		driver.findElement(By.id("RESULT_TextField-3")).sendKeys("Koppal");
		driver.findElement(By.id("RESULT_TextField-4")).sendKeys("12/12/2025");
		driver.findElement(By.id("RESULT_TextArea-5")).sendKeys("Description");
		driver.findElement(By.id("RESULT_FileUpload-6")).sendKeys("/Users/roopad/Downloads/PMO-3395 - Sheet1.csv");
		Thread.sleep(3000);
		driver.findElement(By.id("RESULT_TextField-8")).sendKeys("Test");
		driver.findElement(By.id("RESULT_TextField-9")).sendKeys("Test");
		driver.findElement(By.name("RESULT_TextField-10")).sendKeys("Test Address");
		driver.findElement(By.id("RESULT_TextField-12")).sendKeys("Test");
		new Select(driver.findElement(By.id("RESULT_RadioButton-13"))).selectByVisibleText("Alabama");
		driver.findElement(By.id("RESULT_TextField-14")).sendKeys("583231");
		driver.findElement(By.id("RESULT_TextField-15")).sendKeys("9999999999");
		driver.findElement(By.id("RESULT_TextField-16")).sendKeys("test@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input.submit_button")).click();
		
		String successMsg = driver.findElement(By.tagName("h1")).getText();
		
		if(successMsg.equals("Thank you!")) {
			System.out.println("Proposal form submitted successfully : pass");
		}
		else {
			System.out.println("Unable to sumbit the proposal form : Fail");
		}
		

		// switching the driver from frame to page

		driver.switchTo().defaultContent();
		String header = driver.findElement(By.xpath("//h3[text()='Vehicle Registration Form']")).getText();
		System.out.println(header);

	}

}
