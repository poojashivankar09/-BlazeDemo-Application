package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class PurchasePage {

	WebDriver driver;

	public PurchasePage(WebDriver driver) {
		this.driver = driver;
		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputName")));
	}

	By name = By.id("inputName");
	By address = By.id("address");
	By city = By.id("city");
	By State = By.id("state");
	By ZipCode = By.id("zipCode");
	By CardType = By.id("cardType");
	By creditCard = By.id("creditCardNumber");
	By Month = By.id("creditCardMonth");
	By Year = By.id("creditCardYear");
	By NameOnCard = By.id("nameOnCard");

	By purchaseBtn = By.xpath("//input[@value='Purchase Flight']");

	public void enterDetails(String n, String addr, String c, String state, String zipcode, String cardtype,
			String card, String month, String year, String nameoncard) {

		driver.findElement(name).sendKeys(n);
		driver.findElement(address).sendKeys(addr);
		driver.findElement(city).sendKeys(c);
		driver.findElement(State).sendKeys(state);
		driver.findElement(ZipCode).sendKeys(zipcode);
		driver.findElement(CardType).sendKeys(cardtype);

		// ⭐ Clear month before entering new value
		driver.findElement(Month).clear();
		driver.findElement(Month).sendKeys(month);

		// ⭐ Clear year before entering new value
		driver.findElement(Year).clear();
		driver.findElement(Year).sendKeys(year);

		driver.findElement(creditCard).sendKeys(card);
		driver.findElement(NameOnCard).sendKeys(nameoncard);
	}

	public void clickPurchase() {
		driver.findElement(purchaseBtn).click();
	}
}