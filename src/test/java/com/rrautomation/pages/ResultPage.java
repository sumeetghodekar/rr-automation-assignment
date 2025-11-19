package com.rrautomation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ResultPage {

    WebDriver driver;

    public ResultPage(WebDriver driver) {
        this.driver = driver;  // IMPORTANT
    }

    // Counts results on current page only
    public int getResultsCount() {
        List<WebElement> cards = driver.findElements(
            By.xpath("//div[@class='flex flex-col items-center']")
        );
        return cards.size();
    }

    // Counts total results across all pages
    public int getTotalResultsCount() {

    // Count movie cards on the current page
    List<WebElement> cards = driver.findElements(By.xpath("//div[@class='flex flex-col items-center']"));
    int itemsPerPage = cards.size();

    // Get last page number from pagination
    WebElement lastPageElement = driver.findElement(By.xpath("//ul/li[not(@class='next') and not(@class='break')][last()]"));
    int totalPages = Integer.parseInt(lastPageElement.getText().trim());

    // Calculate total items
    return itemsPerPage * totalPages;
    }

}
