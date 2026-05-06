package popups;

import org.openqa.selenium.By;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class C_4_AuthPopupHandling {

	public static void main(String[] args) {
		
	// Handling Authentication pop up
	// Basic Authentication: username/password	
		
		String username="admin";
		String password="admin";
		
		WebDriver driver = new EdgeDriver();
		
	// 1st way
	// this will not work id usr/pwd contains @ 
		
	//	driver.get("https://"+username+":"+password+"@"+"the-internet.herokuapp.com/basic_auth");
		
		
	// 2nd way	
	// selenium 4.x: 
	// Basic Auth: it will work for user/pwd with @ also	
	// this will work for only chrome and edge driver	

		// Interface to Interface type castings
		((HasAuthentication)driver).register(()-> new UsernameAndPassword(username, password));//()-anonymous function
		driver.get("https://the-internet.herokuapp.com/basic_auth");
		
		String msg = driver.findElement(By.xpath("//div[@id='content']//p")).getText();
		System.out.println(msg);
	}

}
