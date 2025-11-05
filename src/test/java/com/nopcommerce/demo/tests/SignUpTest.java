package com.nopcommerce.demo.tests;

import com.nopcommerce.demo.base.BaseTest;
import com.nopcommerce.demo.pages.HomePage;
import com.nopcommerce.demo.pages.LoginPage;
import com.nopcommerce.demo.pages.SignUpPage;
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
public class SignUpTest extends BaseTest {
    private static final Logger logger = LogManager.getLogger(SignUpTest.class);
    private HomePage homePage;
    private SignUpPage signUpPage;
    @BeforeMethod
    public void setup(){
        homePage = new HomePage(driver);
        signUpPage =  new SignUpPage(driver);
    }
    @DataProvider(name = "LoginData")
    public Object[][] getData() {

        return ExcelUtils.readExcels("src/main/resources/testdata.xlsx","signupData");
    }
    @Test(dataProvider = "LoginData")
    public void testLogin(String gender,String firstName , String lastName,String email ,String password )  {
        homePage.clickRegisterButton();
        signUpPage.clickGender(gender);
        signUpPage.sendFirstName(firstName);
        signUpPage.sendLastName(lastName);
        signUpPage.sendEmail(email);
        signUpPage.sendPassword(password);
        signUpPage.sendConfirmPassword(password);
        signUpPage.registerButtonClick();
        String successMessage = signUpPage.getSuccessMessage();
        Assert.assertEquals(successMessage,"Your registration completed");



    }



}
