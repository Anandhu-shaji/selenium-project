package com.nopcommerce.demo.tests;

import com.nopcommerce.demo.base.BaseTest;
import com.nopcommerce.demo.pages.*;
import com.nopcommerce.demo.utils.ExcelUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class CheckoutTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(CheckoutTest.class);
    private HomePage homePage;
    private SearchResultPage searchResultPage;
    private ShoppingCartPage shoppingCartPage;
    private LoginPage loginPage;
    private CheckoutPage checkoutPage;
    @BeforeMethod
    public  void setup(){
        homePage = new HomePage(driver);
        searchResultPage = new SearchResultPage(driver);
        shoppingCartPage=new ShoppingCartPage(driver);
        loginPage=new LoginPage(driver);
        checkoutPage=new CheckoutPage(driver);

    }
    @DataProvider(name = "checkoutData")
    public Object[][] getData() {

        return ExcelUtils.readExcels("src/main/resources/testdata.xlsx","checkoutData");
    }
    @Test(dataProvider = "checkoutData")
    public void testCheckoutAsGuest(String keyword , String firstName, String lastName,String email,String country, String state,String city ,String address,String zipCode,String phoneNumber) {
        homePage.sendKeyToSearchField(keyword);
        homePage.clickSearchButton();

        searchResultPage.clickAddtoCartButton();

        searchResultPage.clickTopShoppingCartBtn();
        shoppingCartPage.clickTermsOfService();
        shoppingCartPage.clickCheckoutBtn();

        loginPage.clickCheckoutAsGuestBtn();

        checkoutPage.setFirstname(firstName);
        checkoutPage.setLastname(lastName);
        checkoutPage.setEmail(email);
        checkoutPage.selectDropdown(country,"country");
        checkoutPage.selectDropdown(state,"state");
        checkoutPage.setCity(city);
        checkoutPage.setAddress(address);
        checkoutPage.setZipCode(zipCode);
        checkoutPage.setPhoneNumber(phoneNumber);
        checkoutPage.clickContinueBtnInShippingAddress();
        checkoutPage.chooseShippingMethod();
        checkoutPage.clickContinueBtnInShippingMethod();
        checkoutPage.clickContinueBtnInPaymentMethod();
        checkoutPage.clickContinueBtnInPaymentInfo();
        checkoutPage.clickConfirmBtn();
        Boolean flag = checkoutPage.isSuccessMessageContains("Your order has been successfully processed!");
        Assert.assertTrue(flag,"Order not processed.Something went wrong.......");
    }



}
