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

import java.util.List;

@Listeners(TestListener.class)
public class SearchTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(SearchTest.class);
    private HomePage homePage;
    private SearchResultPage searchResultPage;

    @BeforeMethod
    public void setup() {
        homePage = new HomePage(driver);
        searchResultPage = new SearchResultPage(driver);

    }

    @DataProvider(name = "searchData")
    public Object[][] getData() {

        return ExcelUtils.readExcels("src/main/resources/testdata.xlsx", "searchData");
    }

    @Test(dataProvider = "searchData")
    public void searchKeyword(String keyword, String type) {
        logger.info("Start searching keyword test");
        logger.info("Navigating to Home Page and search");
        logger.info("Entering search keyword : {} ", keyword);
        homePage.sendKeyToSearchField(keyword);
        logger.debug("Clicking search button");
        homePage.clickSearchButton();
        logger.debug("Fetching the searched keyword");
        String searchedKeyword = searchResultPage.getSearchedKeyword();
        Assert.assertEquals(searchedKeyword.toLowerCase(), keyword);
        logger.info("Test passed : expected keyword and searched keyword are matching");
        if (type.equalsIgnoreCase("valid")) {
            logger.info("Checking valid PLP");
            List<String> productNames = searchResultPage.getProductNames();
            for (String name : productNames) {

                Assert.assertTrue(name.toLowerCase().contains(keyword),
                        "Product name does not contain " + keyword + ": " + name);
            }
            logger.info("Test passed:List of product contains name : {} ", keyword);
        } else {
            logger.debug("Fetching validation message for invalid search key");
            String validationMessage = searchResultPage.getValidationMessage();
            Assert.assertEquals(validationMessage, "No products were found that matched your criteria.");
            logger.info("Validation message is showing for invalid search");
        }


    }


}
