package actions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContextMenu_RightClick {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		By context=By.xpath("//span[text()='right click me']");
		By contextMenus=By.xpath("//ul/li[contains(@class,'context-menu-icon')]");
		
		Actions act=new Actions(driver);
		act.contextClick(driver.findElement(context)).build().perform();
		
		driver.findElement(By.xpath("//span[text()='Cut']")).click();		
		
//		List<WebElement> contectMenuList = driver.findElements(contextMenus);
//		
//		for (WebElement e : contectMenuList) {
//			String text = e.getText();
//			System.out.println(text);
//			if (text.equals("edit")) {
//				e.click();
//			}
//		}
		
	}

}
