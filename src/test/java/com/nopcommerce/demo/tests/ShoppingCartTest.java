package com.nopcommerce.demo.tests;

import com.nopcommerce.demo.base.BaseTest;
import com.nopcommerce.demo.pages.HomePage;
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

@Listeners(TestListener.class)
public class ShoppingCartTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(ShoppingCartTest.class);
    private HomePage homePage;
    private SearchResultPage searchResultPage;
    private ShoppingCartPage shoppingCartPage;

    @BeforeMethod
    public void setup() {
        homePage = new HomePage(driver);
        searchResultPage = new SearchResultPage(driver);
        shoppingCartPage = new ShoppingCartPage(driver);

    }

    @DataProvider(name = "shoppingCartData")
    public Object[][] getData() {

        return ExcelUtils.readExcels("src/main/resources/testdata.xlsx", "shoppingCart");
    }

    @Test(dataProvider = "shoppingCartData")
    public void testShoppingCart(String keyword) {
        logger.info("Start Shopping Cart testing");
        logger.info("Navigating to Home Page");
        homePage.sendKeyToSearchField(keyword);
        homePage.clickSearchButton();
        logger.debug("");
        String productName = searchResultPage.getProductName();
        logger.debug("Clicking 'Add to Cart'");
        searchResultPage.clickAddToCartButton();
        String popUpMessage = searchResultPage.getNotificationMessage();
        Assert.assertEquals(popUpMessage, "The product has been added to your shopping cart");
        logger.info("Product added to cart successfully");
        logger.debug("Navigating to Shopping Cart page");
        searchResultPage.clickTopShoppingCartBtn();
        String pageTitle = shoppingCartPage.getTitle();
        Assert.assertEquals(pageTitle, "Shopping cart");
        logger.info("Navigated to Shopping Cart page");
        String productNameFromCart = shoppingCartPage.getProductName();
        Assert.assertEquals(productNameFromCart, productName);
        logger.info("Product present in cart: {}", productNameFromCart);
    }


}
