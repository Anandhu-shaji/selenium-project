package com.nopcommerce.demo.tests;

import com.nopcommerce.demo.base.BaseTest;
import com.nopcommerce.demo.pages.HomePage;
import com.nopcommerce.demo.pages.LoginPage;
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
public class LoginTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(LoginTest.class);
    private HomePage homePage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setup() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
    }

    @DataProvider(name = "LoginData")
    public Object[][] getData() {
        return ExcelUtils.readExcels("src/main/resources/testdata.xlsx", "loginData");
    }

    @Test(dataProvider = "LoginData")
    public void testLogin(String email, String password, String type) {
        logger.info("Starting login test.........");
        homePage.loginButtonClick();
        loginPage.setEmailId(email);
        loginPage.setPassword(password);
        loginPage.loginButtonClick();
        if (type.equalsIgnoreCase("ValidUser")) {
            logger.info("Valid user..........");
            Boolean logOutButton = homePage.isLogoutButtonDisplayed();
            Assert.assertTrue(logOutButton, "Log out button is not displayed");
            logger.info("Successfully logged in");
            homePage.clickLogOutButton();
            logger.info("Clicked log out button");
        } else {
            logger.info("Invalid user...........");
            String loginErrorMessage = loginPage.getLoginErrorMessage();
            Assert.assertEquals(loginErrorMessage, "Login was unsuccessful. Please correct the errors and try again.\nNo customer account found");
            logger.info("Invalid user login test passed");
        }

    }


}
