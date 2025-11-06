package com.nopcommerce.demo.tests;

import com.nopcommerce.demo.base.BaseTest;
import com.nopcommerce.demo.pages.HomePage;
import com.nopcommerce.demo.pages.LoginPage;
import com.nopcommerce.demo.pages.SearchResultPage;
import com.nopcommerce.demo.pages.ShoppingCartPage;
import com.nopcommerce.demo.reporting.TestListener;
import com.nopcommerce.demo.utils.ExcelUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
public class ShoppingCartTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(ShoppingCartTest.class);
    private HomePage homePage;
    private SearchResultPage searchResultPage;
    private ShoppingCartPage shoppingCartPage;
    @BeforeMethod
    public  void setup(){
        homePage = new HomePage(driver);
        searchResultPage = new SearchResultPage(driver);
        shoppingCartPage=new ShoppingCartPage(driver);

    }
    @DataProvider(name = "shoppingCartData")
    public Object[][] getData() {

        return ExcelUtils.readExcels("src/main/resources/testdata.xlsx","shoppingCart");
    }
    @Test(dataProvider = "shoppingCartData")
    public void testShoppingCart(String keyword )  {
        homePage.sendKeyToSearchField(keyword);
        homePage.clickSearchButton();
        String prooductName = searchResultPage.getProductName();
        searchResultPage.clickAddtoCartButton();
        String popUpMessage= searchResultPage.getNotificationMessage();
        Assert.assertEquals(popUpMessage,"The product has been added to your shopping cart");
        searchResultPage.clickTopShoppingCartBtn();
        String pageTitle=shoppingCartPage.getTitle();
        Assert.assertEquals(pageTitle,"Shopping cart");
        String productNameFromCart= shoppingCartPage.getProductName();
        Assert.assertEquals(productNameFromCart,prooductName);









    }



}
