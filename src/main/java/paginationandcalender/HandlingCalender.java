package paginationandcalender;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class HandlingCalender {
	static WebDriver driver;
	static Actions act;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://dashboard-int.uat-riskcovry.com/console/agent/signin/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@name='userName']")).sendKeys("admin@angleone.com");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("UmboFL@123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[normalize-space()='SIGN IN']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//img[@src='/icons/circleArrowNext.svg']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Policies']")).click();
		driver.findElement(By.xpath("//img[@src='/icons/circleArrowNext.svg']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//img[@src='/icons/calender.svg']")).click();
		Thread.sleep(2000);

		// selectPriviousDates("March", "2025", "12");

		selectPriviousDatesUsingButtons("December", "2025", "31");
	}

	public static void selectPriviousDatesUsingSelect(String month, String year, String day)
			throws InterruptedException {
		act = new Actions(driver);

		Select year_options = new Select(driver.findElement(By.xpath("//span[@class='rdrYearPicker']/select")));
		Thread.sleep(2000);
		year_options.selectByVisibleText(year);

		Select month_options = new Select(driver.findElement(By.xpath("//span[@class='rdrMonthPicker']/select")));
		Thread.sleep(2000);
		month_options.selectByVisibleText(month);
		Thread.sleep(2000);

		WebElement day_ele = driver.findElement(By.xpath("//span[@class='rdrDayNumber']/span[text()='" + day + "']"));
		act.scrollToElement(day_ele).click(day_ele).perform();
		Thread.sleep(2000);

	}

	public static void selectPriviousDatesUsingButtons(String month, String year, String day)
			throws InterruptedException {
		act = new Actions(driver);

		Select year_options = new Select(driver.findElement(By.xpath("//span[@class='rdrYearPicker']/select")));
		Thread.sleep(500);
		String currentYear = year_options.getFirstSelectedOption().getText();
		System.out.println();

		Select month_options = new Select(driver.findElement(By.xpath("//span[@class='rdrMonthPicker']/select")));
		Thread.sleep(500);
		String currentMonth = month_options.getFirstSelectedOption().getText();

		if (Integer.parseInt(day) > 31 || Integer.parseInt(day) <= 0) {
			System.out.println("Wrong day is passed, please pass the day range between 0 to 31 ");
			return;
		}

		while (!(currentYear.equalsIgnoreCase(year) && currentMonth.equalsIgnoreCase(month))) {
			driver.findElement(By.xpath("//button[contains(@class,'rdrPprevButton')]")).click();
			Thread.sleep(500);
			currentYear = year_options.getFirstSelectedOption().getText();
			currentMonth = month_options.getFirstSelectedOption().getText();
		}
		List<WebElement> day_ele = driver.findElements(By.xpath(
				"//div[@class='rdrDays']/button[not(contains(@class,'rdrDayPassive')) and not(contains(@class,'rdrDayDisabled'))]//span[text()='"
						+ day + "']"));
		if (day_ele.isEmpty()) {
			System.out.println("Day " + day + " does not exists in " + month + " month");

		} else {
			for (WebElement e : day_ele) {
				act.scrollToElement(e).click(e).perform();
				Thread.sleep(2000);
				System.out.println("Day selected: " + e.getText());
			}

		}

	}
}
