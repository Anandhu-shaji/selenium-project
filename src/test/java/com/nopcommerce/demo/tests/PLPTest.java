package com.nopcommerce.demo.tests;

import com.nopcommerce.demo.base.BaseTest;
import com.nopcommerce.demo.pages.HomePage;
import com.nopcommerce.demo.pages.SearchResultPage;
import com.nopcommerce.demo.reporting.TestListener;
import com.nopcommerce.demo.utils.ExcelUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class PLPTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(PLPTest.class);
    private HomePage homePage;
    private SearchResultPage searchResultPage;

    @BeforeMethod
    public void setup() {
        homePage = new HomePage(driver);
        searchResultPage = new SearchResultPage(driver);

    }

    @DataProvider(name = "PLPData")
    public Object[][] getData() {

        return ExcelUtils.readExcels("src/main/resources/testdata.xlsx", "PLPData");
    }

    @Test(dataProvider = "PLPData")
    public void filterByPriceTest(String keyWord, String minPrice, String maxPrice, String productTitle, String options) {
        logger.info("Start PLP filter by price test");
        logger.debug("Send {} to product search bar", keyWord);
        homePage.sendKeyToSearchField(keyWord);
        logger.debug("Clicking search button");
        homePage.clickSearchButton();
        logger.info("Navigated to PLP");
        double expectedMin = Double.parseDouble(minPrice);
        double expectedMax = Double.parseDouble(maxPrice);

        logger.debug("Selecting {} and {} from the slider", minPrice, maxPrice);
        searchResultPage.moveSlider(expectedMin, expectedMax);
        double actualMin = searchResultPage.getSelectedMin();
        double actualMax = searchResultPage.getSelectedMax();
        boolean condition = ((actualMin >= expectedMin) && (actualMax <= expectedMax));
        logger.info("Products filtered correctly: {}", condition);
        Assert.assertTrue(condition, "Condition failed (min and max prices are greater than actual)");
        logger.info("Filter by price range validation passed");
    }

    @Test(dataProvider = "PLPData")
    public void categoriesTest(String keyWord, String minPrice, String maxPrice, String expectedTitle, String options) {
        logger.info("Start PLP filter by {} cateogery", keyWord);
        logger.debug("Send {} to product search bar", keyWord);
        homePage.sendKeyToSearchField(keyWord);
        logger.debug("Clicking search button");
        homePage.clickSearchButton();
        logger.info("Navigated to PLP");
        logger.debug("Clicking Category");
        searchResultPage.clickCategory();
        String pageTitle = searchResultPage.getPageTitle();
        logger.info("Checking the page tile is {}", expectedTitle);
        Assert.assertEquals(pageTitle, expectedTitle);
        logger.info("Category filter test passed");

    }

    @Test(dataProvider = "PLPData")
    public void sortTest(String keyWord, String minPrice, String maxPrice, String expectedTitle, String options) {
        logger.info("Start PLP sort by {} ", options);
        homePage.sendKeyToSearchField(keyWord);
        logger.debug("Clicking search button");
        homePage.clickSearchButton();
        logger.info("Navigated to PLP");
        //Click Sort button
        logger.debug("Selecting {} from sort by", options);
        searchResultPage.selectDropDown(options);
        logger.info("Checking the PLP is sorted by {}", options);
        boolean isSorted = searchResultPage.sortedPLP();
        Assert.assertTrue(isSorted, "PLP is not sorted low to high");
        logger.info("PLP is sorted according to Low to High");

    }


}
