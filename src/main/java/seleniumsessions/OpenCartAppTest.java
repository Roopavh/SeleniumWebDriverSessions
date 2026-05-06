package seleniumsessions;

import java.net.MalformedURLException;
import java.net.URL;

public class OpenCartAppTest {

	public static void main(String[] args) throws MalformedURLException {

		BrowserUtil brUtil = new BrowserUtil();

		brUtil.initDriver("firefox");// Launch the browser

		// brUtil.launchURL("https://www.google.com"); //enter the url

		// check with URL class
		URL url=new URL("https://www.google.com");
		brUtil.launchURL(url);

		// checkpoints/validation
		String actTitle = brUtil.pageTitle();
		if (actTitle.equals("Google")) {
			System.out.println("Title is correct : Pass");
		} else {
			System.out.println("Title is not correct : Fail ");
		}

		String actUrl = brUtil.getPageURL();
		if (actUrl.contains("google.com")) {
			System.out.println("Login page url is correct : Pass");
		} else {
			System.out.println("Login page url is not correct : Fail");

		}

		brUtil.closeBrowser();
	}

}
