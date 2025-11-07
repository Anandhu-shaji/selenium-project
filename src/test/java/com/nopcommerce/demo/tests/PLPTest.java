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
//    @DataProvider(name = "searchData")
//    public Object[][] getData() {
//
//        return ExcelUtils.readExcels("src/main/resources/testdata.xlsx","searchData");
//    }
//
//    @Test(dataProvider = "searchData")
    @Test
    public void searchKeyword() throws InterruptedException {
        homePage.sendKeyToSearchField("phone");
        homePage.clickSearchButton();
        //Filter by price
        Thread.sleep(300);
        searchResultPage.moveSlider(700.0,1000.00);
        Thread.sleep(300);
        String min = searchResultPage.getSelectedMin();
        String max = searchResultPage.getSelectedMax();
        System.out.println(min + " : "+max);




    }



}
