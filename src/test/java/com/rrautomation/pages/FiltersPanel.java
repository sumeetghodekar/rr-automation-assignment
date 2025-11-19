// package com.rrautomation.pages;

// import org.openqa.selenium.By;
// import org.openqa.selenium.JavascriptExecutor;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.WebElement;
// import org.openqa.selenium.support.ui.ExpectedConditions;
// import org.openqa.selenium.support.ui.WebDriverWait;

// import java.time.Duration;
// import java.util.List;

// public class FiltersPanel {

//     private WebDriver driver;

//     // DROPDOWNS 
//     private By typeDropdown = By.xpath("(//div[contains(@class,'css-1hwfws3')])[1]");
//     private By typeDropdown1 = By.xpath(" //div[@class=' css-1hwfws3']/div[contains(text(),'Movie')]");
//     private By genreDropdown = By.xpath("(//div[contains(@class,'css-1hwfws3')])[2]");
//     private By yearStartDropdown = By.xpath("(//div[contains(@class,'css-1hwfws3')])[3]");
//     private By yearValue = By.xpath("//div[@class=' css-1hwfws3']/div[contains(text(),'2000')]");
//     private By yearEndDropdown = By.xpath("(//div[contains(@class,'css-1hwfws3')])[4]");

//     // OPTIONS SHOWN AFTER CLICK
//     //private By selectOptions = By.cssSelector("div.css-yt9eca-option");
//     private By selectOptions = By.xpath("//div[@class=' css-26l3qy-menu']");

//     // RATING
//     //private By fiveStars = By.xpath("//div[@role='radio']");

//     public FiltersPanel(WebDriver driver) {
//         this.driver = driver;
//     }


//     // FILTER METHODS
//     public void selectType(String type) {
//         driver.findElement(typeDropdown).click();
//         driver.findElement(typeDropdown1).click();
//     }

//     public void selectGenre() {
//         driver.findElement(genreDropdown).click();
//         List<WebElement> options = driver.findElements(selectOptions);

//         for (WebElement opt : options) {
//             if (opt.getText().contains("Comedy")) {
//                 opt.click();
//                 break;
//             }
//         }
//     }

//     public void selectYearStart() {
//         driver.findElement(yearStartDropdown).click();
//         //driver.findElement(yearStartDropdown).clear();
//         List<WebElement> options = driver.findElements(selectOptions);

//         for (WebElement opt : options) {
//             String text = opt.getText();
//             System.out.println(text);
//             if (opt.getText().contains("1903")) {
//                 opt.click();
//                 break;
//             }
//         }
//     }

//     public void selectYearEnd() {
//         driver.findElement(yearEndDropdown).click();
//         List<WebElement> options = driver.findElements(selectOptions);

//         for (WebElement opt : options) {
//             String text = opt.getText();
//             System.out.println(text);
//             if (opt.getText().contains("2021")) {
//                 opt.click();
//                 break;
//             }
//         }
//     }

// public void selectRatingFiveStar() {
//     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//     JavascriptExecutor js = (JavascriptExecutor) driver;

//     for (int i = 1; i <= 4; i++) {
//         WebElement star = wait.until(ExpectedConditions.elementToBeClickable(
//             By.xpath("(//div[@role='radio']/div[@class='rc-rate-star-second'])[" + i + "]")
//         ));
//         js.executeScript("arguments[0].click();", star);
//     }
// }

// }

package com.rrautomation.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class FiltersPanel {

    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    // DROPDOWNS
    private By typeDropdown       = By.xpath("(//div[contains(@class,'css-1hwfws3')])[1]");
    private By genreDropdown      = By.xpath("(//div[contains(@class,'css-1hwfws3')])[2]");
    private By yearStartDropdown  = By.xpath("(//div[contains(@class,'css-1hwfws3')])[3]");
    private By yearEndDropdown    = By.xpath("(//div[contains(@class,'css-1hwfws3')])[4]");

    // ACTUAL OPTIONS INSIDE DROPDOWN
    private By selectOptions = By.xpath("//div[contains(@class,'option')]");

    public FiltersPanel(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;
    }

    // GENERIC DROPDOWN SELECTOR
    private void selectFromDropdown(By dropdown, String value) {
        wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(selectOptions));

        List<WebElement> options = driver.findElements(selectOptions);

        for (WebElement opt : options) {
            if (opt.getText().trim().equalsIgnoreCase(value)) {
                js.executeScript("arguments[0].scrollIntoView(true);", opt);
                js.executeScript("arguments[0].click();", opt);
                return;
            }
        }
        throw new RuntimeException("Option not found: " + value);
    }

    // FILTER METHODS
    public void selectType(String type) {
        selectFromDropdown(typeDropdown, type);
    }

    public void selectGenre(String genre) {
        selectFromDropdown(genreDropdown, genre);
    }

    public void selectYearStart(String year) {
        selectFromDropdown(yearStartDropdown, year);
    }

    public void selectYearEnd(String year) {
        selectFromDropdown(yearEndDropdown, year);
    }

    public void selectRatingFiveStar() {
        for (int i = 1; i <= 5; i++) {
            WebElement star = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[@role='radio']/div[@class='rc-rate-star-second'])[" + i + "]")
            ));
            js.executeScript("arguments[0].click();", star);
        }
    }
}
