package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class C_31_SelectMultiSelectionDropDown {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://html.com/attributes/select-multiple/");

		WebElement dropDownEle = driver.findElement(By.xpath("//select[@multiple]"));

		Select select = new Select(dropDownEle);

		System.out.println(select.isMultiple());

		if (select.isMultiple()) {   // to check for multiselection drowndown
			System.out.println("Multi Selection is possible");
			
			select.selectByVisibleText("James's flamingo");
			select.selectByVisibleText("Lesser flamingo");
			select.selectByVisibleText("Chilean flamingo");
			
		}
		select.deselectByVisibleText("Chilean flamingo");
		select.deselectAll();

	}

}
