package actions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingSingleLevelMenuAndSubMenu {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/30-day-free-trial");
		
		
		
		By solutions=By.linkText("Solutions");
		By starter=By.partialLinkText("Starter");
		
		By whyOrangeHRM=By.linkText("Why OrangeHRM");
		By stakeHolder=By.partialLinkText("Stakeholder Solutions");
		
	//	handleParentAndSubMenu(solutions, starter);
		handleParentAndSubMenu(whyOrangeHRM, stakeHolder);

		
	}
	
	//handling single level parent and child menus
	public static void handleParentAndSubMenu(By parentMenu, By subMenu) throws InterruptedException {
		Actions act=new Actions(driver);
		act.moveToElement(getElement(parentMenu)).build().perform();
		Thread.sleep(2000);
		getElement(subMenu).click();
		
	}
	
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
