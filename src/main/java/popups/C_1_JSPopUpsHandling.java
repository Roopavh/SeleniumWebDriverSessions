package popups;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C_1_JSPopUpsHandling {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
//		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
//		
//		Thread.sleep(2000);
//		
		// active modal -JS pop ups
		
//		//JS-alert-popup
//		Alert alert = driver.switchTo().alert();//switching the driver from main page to pop ups
//		String text = alert.getText();
//		System.out.println(text);
//		alert.accept();//used for click on OK button on the pop ups
//		alert.dismiss();//used for closing the pop up like clicking on escape button
		
		//JS-confirm-popup
		
//		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
//		
//		Thread.sleep(2000);
//		
//		Alert alert=driver.switchTo().alert();
//		String text = alert.getText();
//		System.out.println(text);
//		alert.accept();
//		alert.dismiss();//cancel the pop up
//		
		//JS-prompt-pop up
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Thread.sleep(2000);
		Alert alert = driver.switchTo().alert();
		String text = alert.getText();
		System.out.println(text);
		alert.sendKeys("Test automation");
		Thread.sleep(2000);
		alert.accept();
		
		
		
		 
		
		
		
	}

}
