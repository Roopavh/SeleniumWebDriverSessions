package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class C_27_CricInfoWebTable {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get(
				"https://www.espncricinfo.com/series/ireland-in-bangladesh-2025-26-1506008/bangladesh-vs-ireland-1st-t20i-1506014/full-scorecard");

//		getWktTakerName("Paul Stirling");
//		List<String> scoreCard = getScoreCard("Paul Stirling");
//		System.out.println(scoreCard.size());
//		System.out.println(scoreCard);

		getAllPlayersName("Ireland");

//		List<WebElement> bScore = driver.findElements(By.xpath("//span[text()='Matthew Humphreys']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]"));
//		List<String> bScoreList=new ArrayList<String>();
//		for (WebElement e : bScore) {
//			String text = e.getText();
//			bScoreList.add(text);
//			System.out.println(text);
//		}
	}

	public static List<String> getAllPlayersName(String countryName) {
		List<WebElement> allPlayersName = driver.findElements(By.xpath("//span[text()='" + countryName
				+ "']//ancestor::div/following-sibling::div[@class='ds-p-0']//table[contains(@class,'ci-scorecard-table')]//a"));
		List<String> allPlayersNameList = new ArrayList<String>();
		System.out.println(allPlayersName.size());
		for (WebElement e : allPlayersName) {
			String text = e.getText();
			allPlayersNameList.add(text);
		}
		System.out.println("All players of " + countryName + " " + allPlayersNameList);
		return allPlayersNameList;
	}

	public static List<String> getScoreCard(String playerName) {
		List<WebElement> scoreList = driver.findElements(By.xpath("//span[text()='" + playerName
				+ "']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]"));
		List<String> scoreCardList = new ArrayList<String>();
		for (WebElement e : scoreList) {
			String text = e.getText();
			scoreCardList.add(text);
		}
		return scoreCardList;
	}

	public static void getWktTakerName(String playerName) {
		String wktTakerName = driver
				.findElement(By.xpath("//span[text()='" + playerName + "']/ancestor::td/following-sibling::td"))
				.getText();
		System.out.println(wktTakerName);
	}
}
