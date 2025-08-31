package com.makeMyTrip;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MakeMyTripAutomation {

	public static void main(String[] args) {
		// Opening Website
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		WebDriver wd = new ChromeDriver(options);
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(15));
		wd.get("https://www.makemytrip.com/");

		// Closing modular Pop up
		By popUpCloseButtonLocator = By.xpath("//span[@data-cy='closeModal']");
		WebElement popUpCloseButton = wait.until(ExpectedConditions.elementToBeClickable(popUpCloseButtonLocator));
		popUpCloseButton.click();

		By fromCityLabelLocator = By.xpath("//label[@for='fromCity']");
		WebElement fromCityLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityLabelLocator));
		fromCityLabel.click();

		By fromCityTxtBoxLocator = By.xpath("//input[@placeholder='From']");
		WebElement fromCityTxtBox = wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityTxtBoxLocator));
		fromCityTxtBox.sendKeys("Pune");

		By fromCitySuggestionListLocator = By
				.xpath("//p[text()='SUGGESTIONS ']//parent::div//following-sibling::ul/li");
		Boolean elementState = wait.until(ExpectedConditions.and(
				ExpectedConditions.visibilityOfAllElementsLocatedBy(fromCitySuggestionListLocator),
				ExpectedConditions.numberOfElementsToBeLessThan(fromCitySuggestionListLocator, 12)));
		List<WebElement> fromCitySuggestionList = null;
		if (elementState) {
			fromCitySuggestionList = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(fromCitySuggestionListLocator));
		}
		System.out.println(fromCitySuggestionList.size());

		fromCitySuggestionList.stream().map(x -> x.getText()).forEach(System.out::println);

		fromCitySuggestionList.get(0).click();

		By toCityLabelLocator = By.xpath("//label[@for='toCity']");
		WebElement toCityLabel = wait.until(ExpectedConditions.elementToBeClickable(toCityLabelLocator));
		toCityLabel.click();

		By toCityTextBoxLocator = By.xpath("//input[@placeholder='To']");
		WebElement toCityTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityTextBoxLocator));
		toCityTextBox.sendKeys("New Delhi");

		By toCitySuggestionListLocator = By.xpath("//p[text()='SUGGESTIONS ']//parent::div//following-sibling::ul/li");
		elementState = wait.until(
				ExpectedConditions.and(ExpectedConditions.visibilityOfAllElementsLocatedBy(toCitySuggestionListLocator),
						ExpectedConditions.numberOfElementsToBeMoreThan(toCitySuggestionListLocator, 11)));
		List<WebElement> toCitySuggestionList = null;
		if (elementState) {
			toCitySuggestionList = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(toCitySuggestionListLocator));
		}

		toCitySuggestionList.stream().map(x -> x.getText()).forEach(System.out::println);
		toCitySuggestionList.get(0).click();

		LocalDate targetDate = LocalDate.now();
		targetDate = targetDate.plusDays(6);
		String targetMonth = targetDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
		int targetYear = targetDate.getYear();
		int targetDay = targetDate.getDayOfMonth();

		By clanedarMonthLocator = By.xpath(
				"//div[text()='" + targetMonth + " " + targetYear + "']//ancestor::div[@class='DayPicker-Month']");
		WebElement calendarMonth = wait.until(ExpectedConditions.visibilityOfElementLocated(clanedarMonthLocator));

		By dateLocator = By.xpath(".//p[text()='" + targetDay + "']//parent::div");
		WebElement date = calendarMonth.findElement(dateLocator);
		date.click();

	}

}
