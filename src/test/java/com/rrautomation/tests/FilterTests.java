package com.rrautomation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.rrautomation.base.BaseTest;
import com.rrautomation.pages.FiltersPanel;
import com.rrautomation.pages.HomePage;
import com.rrautomation.pages.ResultPage;

public class FilterTests extends BaseTest {

    @Test(priority = 0)
    public void navigateToHomePage() throws InterruptedException {

        // Open Homepage
        HomePage home = new HomePage(driver);
        home.open();
        Assert.assertTrue(driver.getCurrentUrl().contains("discover"));
    
        //Apply Filter 
        FiltersPanel filter = new FiltersPanel(driver);
        filter.selectType("Movie");
        filter.selectGenre("Action");
        filter.selectYearStart("2000");
        filter.selectYearEnd("2020");
        filter.selectRatingFiveStar();

        // Validate Results
        ResultPage results = new ResultPage(driver);
        int count = results.getResultsCount();
        System.out.println("Results count = " + count);

        Assert.assertTrue(count > 0, "No results returned after filtering!");
    }

    }

