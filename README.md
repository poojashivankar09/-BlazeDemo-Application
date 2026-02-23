# BlazeDemo Automation Project

This is a **Selenium WebDriver automation project** for the [BlazeDemo](https://blazedemo.com) website.  
The project is implemented using **Java**, **TestNG**, and **Maven** following the **Page Object Model (POM)** design pattern.  
It includes test scripts for flight booking and form validation, structured in a way to maintain reusability and scalability.

---

## Project Overview

BlazeDemo is a sample flight booking web application.  
This automation project is designed to test the following scenarios:

1. Verify the home page is displayed correctly.
2. Search for flights between cities.
3. Book a flight with valid information.
4. Validate error messages for invalid or blank credit card inputs.
5. Capture screenshots for reporting purposes.
6. Generate TestNG reports (and optionally Extent Reports).

---

## Project Structure

BlazeDemoProject/
├── src/
│   └── test/java/
│       ├── com.blazedemo.pages/
│       │   ├── HomePage.java
│       │   ├── ReservePage.java
│       │   ├── PurchasePage.java
│       │   └── ConfirmationPage.java
│       ├── com.blazedemo.tests/
│       │   └── FlightBookingTest.java
│       └── com.blazedemo.utils/
│           ├── BaseTest.java
│           ├── ConfigReader.java
│           └── ScreenshotUtil.java
├── pom.xml
├── testng.xml
├── README.md


## Explanation of Structure

1. src/test/java/com.blazedemo.pages/

Contains Page Object classes for each UI page:

HomePage.java → Select departure/destination, find flights.

ReservePage.java → Choose flights from the list.

PurchasePage.java → Enter passenger & payment info.

ConfirmationPage.java → Verify booking confirmation.


2. src/test/java/com.blazedemo.tests/

Contains TestNG test classes:

FlightBookingTest.java → Includes all test methods for booking and verification.


3. src/test/java/com.blazedemo.utils/

Utility classes for reusability:

BaseTest.java → Setup/teardown WebDriver, base test config.

ConfigReader.java → Read configuration from config.properties.

ScreenshotUtil.java → Capture screenshots during tests.

4. pom.xml → Maven dependencies (Selenium, TestNG, WebDriverManager, etc.)

5. testng.xml → TestNG suite configuration (test classes and groups)

6. README.md → Project guide and instructions.

7. target/ → Maven build folder (auto-generated)



## Dependencies

All dependencies are managed via **Maven (pom.xml)**. Key dependencies include:

| Dependency        | Purpose                                  |
|------------------|------------------------------------------|
| Selenium WebDriver | Browser automation                        |
| TestNG            | Test framework                             |
| WebDriverManager  | Automatic driver management               |
| ExtentReports     | HTML reporting (optional, enhanced report) |




## Test Cases Covered

1. Home Page Verification

     Objective: Verify the home page header and layout are correct.

     Test Steps:

   Launch BlazeDemo homepage.

   Verify page title/header.

   Capture screenshot for verification.

2. Flight Search

     Objective: Verify searching for flights works for valid departure and destination cities.

     Test Steps:

   Select departure city.

   Select destination city.

   Click "Find Flights".

   Verify the list of available flights is displayed.

3. Flight Booking

     Objective: Test booking a flight with valid information.

     Test Steps:

   Choose a flight from the search results.

   Fill passenger and payment details.

   Click "Purchase Flight".

   Verify confirmation page and capture screenshot.

4. Invalid Credit Card Validation

     Objective: Verify error messages for invalid characters in the credit card field.

     Test Steps:

   Leave credit card blank or enter invalid characters.

   Attempt to submit.

   Verify proper validation/error message is shown.

5. Empty Required Fields Validation

     Objective: Ensure required fields cannot be left blank.

     Test Steps:

   Leave mandatory fields empty.

   Submit the form.

   Verify appropriate error messages.



## Extent Reports

1) If integrated, HTML reports will be generated in /test-output/ or a configured path.

2) Screenshots can be embedded into the report using test.addScreenCaptureFromPath().


## Notes

Tests follow Page Object Model (POM) for better maintainability.

You can add more test scenarios under tests/ and corresponding page classes under pages/.

Update testng.xml to include/exclude specific tests or test groups.

## Author

Pooja Shivankar
Email: poojashivankar09@gmail.com
Created: February 2026



