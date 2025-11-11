package com.nopcommerce.demo.tests;

import com.nopcommerce.demo.base.BaseTest;
import com.nopcommerce.demo.pages.HomePage;
import com.nopcommerce.demo.reporting.TestListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class HomePageTests extends BaseTest {
    private static final Logger logger = LogManager.getLogger(HomePageTests.class);
    private HomePage homePage;

    @BeforeMethod
    public void setup() {
        homePage = new HomePage(driver);

    }

    @Test
    public void testHomePageTitle() {
        logger.info("Starting Home page title test");
        String actualTitle = homePage.getTitle();
        logger.debug("Got home page title : " + actualTitle);
        Assert.assertEquals(actualTitle, "nopCommerce demo store");
        logger.info("Test passed");
    }

    @Test
    public void checkNewsletterFieldVisible() {
        logger.info("Starting News letter field validation");
        Boolean newsLetterField = homePage.isNewsLetterFieldDisplayed();
        logger.debug("Got the news letter field");
        Assert.assertTrue(newsLetterField, "News letter field is not displayed");
        logger.info("Test passed");

    }


}
