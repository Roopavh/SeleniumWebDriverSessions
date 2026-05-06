package seleniumsessions;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TopCastingOptions {

	public static void main(String[] args) {
		
		//1. CD=CD only chrome
		//ChromeDriver driver=new ChromeDriver();
		
		//2. WD= new CD
		//valid and recommended
		//only for local execution
		//WebDriver wd=new ChromeDriver();
		
		//3. SC=new CD
		//valid but not recommended->only SC methods available
		//SearchContext sc=new ChromeDriver();
		
		//4. WD = new RWD
		//valid and recommended
		//used when we want to run test cases in remote machine, cloud, AWS, grid
		//WebDriver webDriver=new RemoteWebDriver("remoteAddress", "capabilities");//os/browser
		
		//5. SC= new RWD
		//valid but not recommended
		//SearchContext sc=new RemoteWebDriver("remoteAddress", "capabilities");//os/browser
		
		//6. RWD =new CD
		//valid and recommended
		//local
		//RemoteWebDriver rwd=new ChromeDriver();
		
		//7. ChromiumDriver =new CD
		//valid but not recommended : works only for chromium based browser chrome and edge
		//ChromiumDriver cd=new ChromeDriver();
		//cd= new EdgeDriver();
		
		
		//8. RWD=new RWD
		//valid but only for remote execution
		//RemoteWebDriver rwd=new RemoteWebDriver("RemoteAddress", "Capabilities");//os/browser

	}

}
