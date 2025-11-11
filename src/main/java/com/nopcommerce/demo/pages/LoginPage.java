package com.nopcommerce.demo.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private static final Logger logger = LogManager.getLogger(LoginPage.class);
    private WebDriverWait wait;
    @FindBy(xpath = "//input[@id='Email']")
    private WebElement emailInputField;
    @FindBy(xpath = "//input[@id='Password']")
    private WebElement passwordField;
    @FindBy(xpath = "//button[text()='Log in']")
    private WebElement loginButton;
    @FindBy(xpath = "//div[@class ='message-error validation-summary-errors']")
    private WebElement loginErrorMessage;
    @FindBy(xpath = "//button[@class='button-1 checkout-as-guest-button']")
    private WebElement checkoutAsGuestBtn;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    public void setEmailId(String emailaddress) {
        logger.info("Entering email address : {} ", emailaddress);
        emailInputField.sendKeys(emailaddress);
    }

    public void setPassword(String password) {
        logger.info("Entering password :  ");
        passwordField.sendKeys(password);
    }

    public void loginButtonClick() {
        logger.info("Clicking login button");
        loginButton.click();
    }

    public String getLoginErrorMessage() {
        logger.info("Fetching login error message");
        return loginErrorMessage.getText();
    }

    public void clickCheckoutAsGuestBtn() {
        logger.info("Clicking Checkout as Guest button");
        wait.until(ExpectedConditions.elementToBeClickable(checkoutAsGuestBtn));
        checkoutAsGuestBtn.click();
    }


}
