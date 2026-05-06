package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class NavigationMethods {

	
	public static void main(String[] args) throws MalformedURLException {
		
		//Browser navigations
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		System.out.println(driver.getTitle());

        //navigate to amazon.com
		//to(String url) method internally calling get() method->get() is Synonym for to() method ==>both are used for launching the URL
		
		driver.navigate().to("https://www.amazon.com");//String type
		
		//to(URL url) is overloaded method
	    //driver.navigate().to(new URL("https://www.google.com")); //Object reference ->Its deprecated since v20
		
		System.out.println(driver.getTitle());

		driver.navigate().back();
		System.out.println(driver.getTitle());
		
		driver.navigate().forward();
		System.out.println(driver.getTitle());	
		
		driver.navigate().back();
		System.out.println(driver.getTitle());
		
		driver.navigate().forward();
		System.out.println(driver.getTitle());
		
		driver.navigate().refresh();//refresh the page 
		
		
		
	}

}
