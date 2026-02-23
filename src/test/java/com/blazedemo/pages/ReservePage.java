package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReservePage {

    WebDriver driver;

    public ReservePage(WebDriver driver) {
        this.driver = driver;
    }

    By chooseThisFlightBtn = By.xpath("//tbody/tr[1]/td[1]/input[1]");

    public void chooseFlight() {
        driver.findElements(chooseThisFlightBtn).get(0).click();
    }
}


