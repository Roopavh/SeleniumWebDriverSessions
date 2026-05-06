package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class C_36_JqueryDropDownHAndle {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/");
		Thread.sleep(2000);

		By choice = By.id("justAnInputBox1");
		By choicesList = By
				.xpath("(//div[@class='comboTreeDropDownContainer'])[2]//li/span[@class='comboTreeItemTitle']");

		// tc1: single selection
		 //selectCascadingChoice(choice, choicesList, "choice 6 2 2");

		// tc2: multiple selection
		//selectCascadingChoice(choice, choicesList, "choice 6 2 2", "choice 2", "choice 2 1", "choice 11");

		// tc3:Select all options
		selectCascadingChoice(choice, choicesList, "all");

	}

	/**
	 * This method is used to select drop down choices with three different use
	 * cases 1. Single Selection: selectChoice(choice, choices, "choice 6"); 2.
	 * Multi selection: selectChoice(choice, choicesList, "choice 6", "choice 2",
	 * "choice 2 1", "choice 1"); 3. All selection: Use "all/All/ALL" to select all
	 * the choices : selectChoice(choice, choicesList, "all");
	 * 
	 * @param choice
	 * @param choicesList
	 * @param choiceValue
	 * @return
	 * @throws InterruptedException
	 */

	public static boolean selectChoice(By choice, By choicesList, String... choiceValue) throws InterruptedException {

		// 1. Open the choices list
		driver.findElement(choice).click();
		Thread.sleep(2000);

		List<WebElement> choices = driver.findElements(choicesList);

		// Initialize the flag. It will be set to true if ANY choice is clicked.
		boolean selectionSuccessful = false;

		if (choiceValue != null && choiceValue.length > 0 && choiceValue[0].equalsIgnoreCase("all")) {
			// --- Logic to select all the choices ---
			if (choices.isEmpty()) {
				System.out.println("No choices found to select 'all'.");
			} else {
				System.out.println("Attempting to select 'all' choices...");
				for (WebElement e : choices) {
					e.click();
					selectionSuccessful = true; // Since we clicked all, the selection is successful

				}
			}
		} else if (choiceValue != null && choiceValue.length > 0) {
			// --- Logic to select specific choices ---

			// Loop through all available WebElements
			for (WebElement e : choices) {
				String text = e.getText().trim(); // Get text once and trim it

				// Loop through all desired values provided by the user
				for (String value : choiceValue) {
					if (text.equals(value)) {
						e.click();
						System.out.println("Selected value: " + value);
						selectionSuccessful = true; // Mark as successful
						break; // Stop looking for a match for this specific WebElement (e)
					}
				}
			}
		} else {
			// Handle the case where choiceValue array is null or empty
			System.out.println("Error: No choice values provided to select.");
		}

		// --- Final Check and Return ---

		// The result is returned only ONCE after the entire selection logic has
		// finished.
		if (selectionSuccessful) {
			System.out.println("Selection operation complete. At least one choice was selected.");
			return true;
		} else {
			// This includes cases where "all" was requested but no choices existed,
			// or specific values were requested but not found.
			System.out.println("Selection operation complete. No choices were selected.");
			return false;
		}
	}

	public static boolean selectCascadingChoice(By choice, By choicesList, String... choiceValue)
			throws InterruptedException {

		driver.findElement(choice).click();
		Thread.sleep(2000);

		List<WebElement> choices = driver.findElements(choicesList);

		boolean selectionSuccessful = false;

		if (choiceValue != null && choiceValue.length > 0 && choiceValue[0].equalsIgnoreCase("all")) {
			if (choices.isEmpty()) {
				System.out.println("No choices found to select 'all'.");
			} else {
				System.out.println("Attempting to select 'all' choices...");
				for (WebElement e : choices) {
					WebElement checkbox = e.findElement(By.tagName("input"));
			        if (!checkbox.isSelected()) {
			            e.click();
			            selectionSuccessful = true;
			        }
				}
			}
		} else if (choiceValue != null && choiceValue.length > 0) {

			for (WebElement e : choices) {
				String text = e.getText().trim(); // Get text once and trim it

				for (String value : choiceValue) {
					if (text.equals(value)) {
						e.click();
						System.out.println("Selected value: " + value);
						selectionSuccessful = true; 
						break; 
					}
				}
			}
		} else {
			System.out.println("Error: No choice values provided to select.");
		}

		// --- Final Check and Return ---

		if (selectionSuccessful) {
			System.out.println("Selection operation complete. At least one choice was selected.");
			return true;
		} else {

			System.out.println("Selection operation complete. No choices were selected.");
			return false;
		}
	}

}
