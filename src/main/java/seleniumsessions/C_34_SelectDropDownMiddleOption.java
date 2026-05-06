package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class C_34_SelectDropDownMiddleOption {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/30-day-free-trial");

		By country = By.id("Form_getForm_Country");

		Select select = new Select(driver.findElement(country));
//		int middleOption = (select.getOptions().size() - 1) / 2;
//		select.selectByIndex(middleOption);
		
		//to get list of all selected options
		List<WebElement> allSelectedOptions = select.getAllSelectedOptions();//list of all selected options
		for (WebElement e : allSelectedOptions) {
			String text=e.getText();
			System.out.println(text);
		}
		
		//to get first default option
		String defualtValue=select.getFirstSelectedOption().getText();
		System.out.println(defualtValue);
		
		//to get last option
		select.selectByIndex(select.getOptions().size()-1);
	}
	


}
