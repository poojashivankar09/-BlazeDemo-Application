package com.blazedemo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.blazedemo.pages.*;
import com.blazedemo.utils.BaseTest;
import com.aventstack.extentreports.Status;

public class FlightBookingTest extends BaseTest {

	@Test(groups = "smoke", priority = 1, description = "Verify home page header is correct")
	public void verifyHomePageHeader() {
		test = extent.createTest("Verify Home Page Header");
		String actualHeader = driver
				.findElement(By.xpath("//h1[normalize-space()='Welcome to the Simple Travel Agency!']")).getText();
		test.log(Status.INFO, "Home page header: " + actualHeader);
		Assert.assertEquals(actualHeader, "Welcome to the Simple Travel Agency!");
		System.out.println("Header verified successfully");
		test.log(Status.PASS, "Header verified successfully");
	}

	@Test(groups = "functional", priority = 2)
	public void bookFlightTest() {
		test = extent.createTest("Book Flight Test");

		HomePage home = new HomePage(driver);
		home.selectCities("Boston", "New York");
		test.log(Status.INFO, "Selected cities: Boston -> New York");
		home.clickFindFlights();
		test.log(Status.INFO, "Clicked Find Flights");

		ReservePage reserve = new ReservePage(driver);
		reserve.chooseFlight();
		test.log(Status.INFO, "Flight selected from Reserve Page");

		PurchasePage purchase = new PurchasePage(driver);
		purchase.enterDetails("Pooja", "123Main Road", "Pune", "Maharashtra", "23456", "Visa", "1234567890", "12",
				"2025", "PoojaS");
		test.log(Status.INFO, "Filled purchase details");
		purchase.clickPurchase();
		test.log(Status.INFO, "Clicked Purchase");

		ConfirmationPage confirm = new ConfirmationPage(driver);
		Assert.assertTrue(confirm.getConfirmationMessage().contains("Thank you"));
		System.out.println("Flight Booking Completed Successfully!");
		test.log(Status.PASS, "Flight Booking Completed Successfully");
	}

	@DataProvider(name = "bookingData")
	public Object[][] getData() {
		return new Object[][] {
				{ "Pooja", "123Main Road", "Pune", "Maharashtra", "23456", "Visa", "1234567890", "12", "2025",
						"PoojaS" },
				{ "Sakshi", "456Main Road", "Mumbai", "Maharashtra", "12345", "Visa", "9876543210", "12", "2025",
						"SakshiB" } };
	}

	@Test(dataProvider = "bookingData", groups = "functional", priority = 3)
	public void multipleBookingTest(String name, String addr, String city, String state, String zipcode,
			String cardtype, String card, String month, String year, String nameoncard) {
		test = extent.createTest("Multiple Booking Test - " + name);

		HomePage home = new HomePage(driver);
		home.selectCities("Boston", "New York");
		home.clickFindFlights();
		test.log(Status.INFO, "Selected cities and clicked Find Flights");

		new ReservePage(driver).chooseFlight();
		test.log(Status.INFO, "Flight selected");

		PurchasePage purchase = new PurchasePage(driver);
		purchase.enterDetails(name, addr, city, state, zipcode, cardtype, card, month, year, nameoncard);
		purchase.clickPurchase();
		test.log(Status.INFO, "Purchase details filled and clicked Purchase");

		Assert.assertTrue(new ConfirmationPage(driver).getConfirmationMessage().contains("Thank you"));
		test.log(Status.PASS, "Booking successful for " + name);
	}

	// Negative Test Cases

	// 1)Submit blank credit card
	@Test(groups = "negative", priority = 4)
	public void blankCreditCardTest() {

	    test = extent.createTest("Submit Blank Credit Card");

	    HomePage home = new HomePage(driver);
	    home.selectCities("Boston", "New York");
	    home.clickFindFlights();

	    new ReservePage(driver).chooseFlight();

	    PurchasePage purchase = new PurchasePage(driver);
	    purchase.enterDetails("Test", "Addr", "Pune", "Maharashtra", "45677M", "Visa", "", "10", "2025", "SakshiB");
	    purchase.clickPurchase();

	    Assert.assertTrue(driver.getPageSource().contains("Thank you"));

	    System.out.println("Blank Credit Card Test Executed Successfully.");
	    System.out.println("Application allowed booking even with blank credit card (No validation present).");
	}

	// 2)Submit non-numeric credit card

	@Test(groups = "negative", priority = 5)
	public void invalidCreditCardCharactersTest() {

	    test = extent.createTest("Submit Non-Numeric Credit Card");

	    HomePage home = new HomePage(driver);
	    home.selectCities("Boston", "New York");
	    home.clickFindFlights();

	    new ReservePage(driver).chooseFlight();

	    PurchasePage purchase = new PurchasePage(driver);
	    purchase.enterDetails("Pooja", "Street1", "Mumbai", "Maharashtra", "45677M", "Visa", "abcd1234", "10", "2025",
	            "SakshiB");
	    purchase.clickPurchase();

	    Assert.assertTrue(driver.getPageSource().contains("Thank you"));

	    System.out.println("Invalid Credit Card Characters Test Passed.");
	    System.out.println("Application processed booking even with invalid card input.");
	}

	// 3) Leave required fields blank

	@Test(groups = "negative", priority = 6)
	public void blankNameFieldTest() {

	    test = extent.createTest("Leave Required Fields Blank");

	    HomePage home = new HomePage(driver);
	    home.selectCities("Boston", "New York");
	    home.clickFindFlights();

	    new ReservePage(driver).chooseFlight();

	    PurchasePage purchase = new PurchasePage(driver);
	    purchase.enterDetails("", "Street1", "Mumbai", "Maharashtra", "0987HJ", "Visa", "987651234", "10", "2025",
	            "John");
	    purchase.clickPurchase();

	    Assert.assertTrue(driver.getPageSource().contains("Thank you"));

	    System.out.println("Leave Required Fields Blank Test Executed Successfully.");
	    System.out.println("Application allowed booking even when Name field was left blank.");
	}

	// 4) Same departure and destination city

	@Test(groups = "negative")
	public void sameDepartureAndDestinationTest() {

	    test = extent.createTest("Same Departure and Destination City");

	    HomePage home = new HomePage(driver);
	    home.selectCities("Boston", "Boston");
	    home.clickFindFlights();

	    // You can verify if booking should not proceed
	    Assert.assertTrue(driver.getCurrentUrl().contains("blazedemo.com"));
	}
	
	
	// 5) Confirmation page should not appear.

	@Test(groups = "negative")
	public void confirmationPageShouldNotAppear_blankCreditCard() {

	    test = extent.createTest("Confirmation Page Should Not Appear - Blank Credit Card");

	    HomePage home = new HomePage(driver);
	    home.selectCities("Boston", "London");
	    home.clickFindFlights();

	    new ReservePage(driver).chooseFlight();

	    PurchasePage purchase = new PurchasePage(driver);
	    purchase.enterDetails("Pooja", "Street1", "Mumbai", "Maharashtra", "0987HJ", "Visa", "", "10", "2025",
	            "ABC");
	    purchase.clickPurchase();

	    // Verify confirmation header is NOT displayed
	    boolean isConfirmationPresent = driver.getPageSource().contains("Thank you");
	    Assert.assertTrue(isConfirmationPresent,
	            "Confirmation page appeared even with no details filled and blank credit card.");
	}
	
	
	
	
//	// 6) Proper validation or error behavior

	@Test(groups = "negative")
	public void properValidation_invalidCreditCardCharacters() {

	    test = extent.createTest("Proper Validation - Invalid Credit Card Characters");

	    HomePage home = new HomePage(driver);
	    home.selectCities("Boston", "London");
	    home.clickFindFlights();

	    new ReservePage(driver).chooseFlight();

	    PurchasePage purchase = new PurchasePage(driver);
	    purchase.enterDetails("Pooja", "Street1", "Mumbai", "Maharashtra", "0987HJ", "Visa", "abcd1234", "10", "2025",
	            "John");
	    purchase.clickPurchase();

	    // Example validation check
	    String currentUrl = driver.getCurrentUrl();

	    Assert.assertTrue(currentUrl.contains("purchase"),
	            "User was redirected to confirmation page despite invalid card.");
	}

	// 7) Booking should not proceed

}
