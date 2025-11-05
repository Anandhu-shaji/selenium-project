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

public class SearchTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(SearchTest.class);
    private HomePage homePage;
    private SearchResultPage searchResultPage;
    @BeforeMethod
    public void setup(){
        homePage = new HomePage(driver);
        searchResultPage = new SearchResultPage(driver);

    }
    @DataProvider(name = "searchData")
    public Object[][] getData() {

        return ExcelUtils.readExcels("src/main/resources/testdata.xlsx","searchData");
    }

    @Test(dataProvider = "searchData")
    public void searchKeyword(String keyword , String type)  {
        homePage.sendKeyToSearchField(keyword);
        homePage.clickSearchButton();
        String searchedKeyword=searchResultPage.getSearchedKeyword();
        Assert.assertEquals(searchedKeyword.toLowerCase(),keyword);
        if(type.equalsIgnoreCase("valid")){
            List<String> productNames =  searchResultPage.getProductNames();
            for (String name : productNames) {

                Assert.assertTrue(name.toLowerCase().contains(keyword),
                        "Product name does not contain "+keyword+": " + name);
            }
        }else{
            String validationMessage = searchResultPage.getValidationMessage();
            Assert.assertEquals(validationMessage,"No products were found that matched your criteria.");
        }


    }



}
