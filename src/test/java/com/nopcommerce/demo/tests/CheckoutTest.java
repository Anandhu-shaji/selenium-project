package com.nopcommerce.demo.tests;

import com.aventstack.extentreports.ExtentTest;
import com.nopcommerce.demo.base.BaseTest;
import com.nopcommerce.demo.pages.*;
import com.nopcommerce.demo.reporting.TestListener;
import com.nopcommerce.demo.utils.ExcelUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static com.nopcommerce.demo.reporting.ExtentManager.extent;

@Listeners(TestListener.class)
public class CheckoutTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(CheckoutTest.class);
    private HomePage homePage;
    private SearchResultPage searchResultPage;
    private ShoppingCartPage shoppingCartPage;
    private LoginPage loginPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void setup() {
        homePage = new HomePage(driver);
        searchResultPage = new SearchResultPage(driver);
        shoppingCartPage = new ShoppingCartPage(driver);
        loginPage = new LoginPage(driver);
        checkoutPage = new CheckoutPage(driver);

    }

    @DataProvider(name = "checkoutData")
    public Object[][] getData() {

        return ExcelUtils.readExcels("src/main/resources/testdata.xlsx", "checkoutData");
    }

    @Test(dataProvider = "checkoutData")
    public void testCheckoutAsGuest(String keyword, String firstName, String lastName, String email, String country, String state, String city, String address, String zipCode, String phoneNumber) {
        ExtentTest test = extent.createTest("Guest Checkout test").assignCategory("UI test");
        logger.info("Start guest checkout test ");
        logger.debug("Send {} to the search bar", keyword);
        homePage.sendKeyToSearchField(keyword);
        logger.debug("Clicking 'Product Search icon'");
        homePage.clickSearchButton();
        logger.debug("Clicking 'Add to Cart'");
        searchResultPage.clickAddToCartButton();
        logger.debug("Product added to cart");
        logger.debug("Clicking 'Shopping cart'");
        searchResultPage.clickTopShoppingCartBtn();
        logger.debug("Clicking the terms of service");
        shoppingCartPage.clickTermsOfService();
        logger.debug("Clicking checkout button");
        shoppingCartPage.clickCheckoutBtn();
        logger.debug("Checkout button clicked ");
        logger.debug("Clicking checkout as Guest button");
        loginPage.clickCheckoutAsGuestBtn();

        logger.info("Filling guest user information");
        checkoutPage.setFirstname(firstName);
        checkoutPage.setLastname(lastName);
        checkoutPage.setEmail(email);
        checkoutPage.selectDropdown(country, "country");
        checkoutPage.selectDropdown(state, "state");
        checkoutPage.setCity(city);
        checkoutPage.setAddress(address);
        checkoutPage.setZipCode(zipCode);
        checkoutPage.setPhoneNumber(phoneNumber);

        logger.debug("Clicking continue button from Shipping address page");
        checkoutPage.clickContinueBtnInShippingAddress();
        logger.debug("Selectng Shipping method");
        checkoutPage.chooseShippingMethod();
        logger.debug("Clicking continue button from Shipping method page");
        checkoutPage.clickContinueBtnInShippingMethod();
        logger.debug("Clicking continue button from Payment method page");
        checkoutPage.clickContinueBtnInPaymentMethod();
        logger.debug("Clicking continue button from Payment Info page");
        checkoutPage.clickContinueBtnInPaymentInfo();
        logger.debug("Placing Order....");
        checkoutPage.clickConfirmBtn();
        logger.debug("Verify Order confirmation message");
        Boolean flag = checkoutPage.isSuccessMessageContains("Your order has been successfully processed!");
        Assert.assertTrue(flag, "Order not processed.Something went wrong.......");
        logger.info("Guest checkout test passed successfully");

    }


}
