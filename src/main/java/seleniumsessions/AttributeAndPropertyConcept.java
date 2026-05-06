package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AttributeAndPropertyConcept {
	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		WebElement firstName = driver.findElement(By.id("input-firstname"));
//		String fnamePlaceholderVal=firstName.getAttribute("placeholder");//This is deprecated
//		System.out.println(fnamePlaceholderVal);
		
		//To interact DOM attribute and property 
		String fnamePlaceholderVal=firstName.getDomAttribute("placeholder");//pass the attribute and get the attribute value
		System.out.println(fnamePlaceholderVal);
		
		String placeholderPropVal=firstName.getDomProperty("placeholder");//pass the property and get property value
		System.out.println(placeholderPropVal);
		
		String localname=firstName.getDomProperty("localName");
		System.out.println(localname);
		
		
		String isdisabled=driver.findElement(By.xpath("//*[@id=\"content\"]/form/div/div/input[2]")).getDomProperty("disabled");
		System.out.println(isdisabled);
		
		String imgSource=doGetElementDomProperty(By.xpath("//*[@id=\"logo\"]/a/img"), "src");
		System.out.println(imgSource);
	}
	
	public static String doGetElementDomAttributeValue(By locator, String attName) {
		return getElement(locator).getDomAttribute(attName);	
	}
	
	public static String  doGetElementDomProperty(By locator, String propName) {
		return getElement(locator).getDomProperty(propName);
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
