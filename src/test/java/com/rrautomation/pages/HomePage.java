package com.rrautomation.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class HomePage {

    private WebDriver driver;

    private By searchButton = By.xpath("//input[@placeholder='SEARCH']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() throws InterruptedException {
        Thread.sleep(1000);
        driver.get("https://tmdb-discover.surge.sh");
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }
}
