package com.nopcommerce.demo.tests;

import com.nopcommerce.demo.base.BaseTest;
import com.nopcommerce.demo.pages.HomePage;
import com.nopcommerce.demo.pages.SearchResultPage;
import com.nopcommerce.demo.utils.ExcelUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

public class PLPTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(PLPTest.class);
    private HomePage homePage;
    private SearchResultPage searchResultPage;
    @BeforeMethod
    public void setup(){
        homePage = new HomePage(driver);
        searchResultPage = new SearchResultPage(driver);

    }
    @DataProvider(name = "PLPData")
    public Object[][] getData() {

        return ExcelUtils.readExcels("src/main/resources/testdata.xlsx","PLPData");
    }

    @Test(dataProvider = "PLPData")
    public void filterByPriceTest(String keyWord,String minPrice,String maxPrice,String productTitle) {
        homePage.sendKeyToSearchField(keyWord);
        homePage.clickSearchButton();
        //Filter by price
        double expectedMin=Double.parseDouble(minPrice);
        double expectedMax=Double.parseDouble(maxPrice);
        searchResultPage.moveSlider(expectedMin,expectedMax);
        double actualMin = searchResultPage.getSelectedMin();
        double actualMax = searchResultPage.getSelectedMax();
        System.out.println(actualMin + " : "+actualMax);
        boolean condition = ((actualMin>=expectedMin) && (actualMax<=expectedMax));
        Assert.assertTrue(condition,"Condition failed (min and max prices are greater than actual)");
    }
    @Test(dataProvider = "PLPData")
    public void categoriesTest(String keyWord,String minPrice,String maxPrice,String expectedTitle) {
        homePage.sendKeyToSearchField(keyWord);
        homePage.clickSearchButton();
        //Click book Category
        searchResultPage.clickCategory();
        String pageTitle = searchResultPage.getPageTitle();
        Assert.assertEquals(pageTitle,expectedTitle);

    }
    @Test(dataProvider = "PLPData")
    public void sortTest(String keyWord,String minPrice,String maxPrice,String expectedTitle) {
        homePage.sendKeyToSearchField("book");
        homePage.clickSearchButton();
        //Click Sort button
        searchResultPage.selectDropDown("Price: Low to High");
        boolean isSorted = searchResultPage.sortedPLP();
        Assert.assertTrue(isSorted,"PLP is not sorted low to high");


    }




}
