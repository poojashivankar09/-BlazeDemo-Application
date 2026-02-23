package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	By headerText = By.tagName("h1");
	By departure = By.name("fromPort");
	By destination = By.name("toPort");
	By findFlightsBtn = By.xpath("//input[@value='Find Flights']");

	public String getHeaderText() {
		return driver.findElement(headerText).getText();
	}

	public void selectCities(String from, String to) {
		driver.findElement(departure).sendKeys(from);
		driver.findElement(destination).sendKeys(to);
	}

	public void clickFindFlights() {
		driver.findElement(findFlightsBtn).click();
	}
}
