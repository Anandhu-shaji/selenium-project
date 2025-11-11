package com.nopcommerce.demo.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    private static final Logger logger = LogManager.getLogger(HomePage.class);
    private WebDriver driver;
    @FindBy(xpath = "//img[@alt='nopCommerce demo store']")
    private WebElement pageTitle;
    @FindBy(xpath = "//div[@class='newsletter-email']")
    private WebElement newsLetterField;
    @FindBy(xpath = "//a[text() = 'Log in']")
    private WebElement loginButton;
    @FindBy(xpath = "//a[text()='Log out']")
    private WebElement logOutButton;
    @FindBy(xpath = "//input[@id='small-searchterms']")
    private WebElement searchInputField;
    @FindBy(xpath = "//button[@class='button-1 search-box-button' and text()='Search']")
    private WebElement searchButton;
    @FindBy(xpath = "//a[@class='ico-register']")
    private WebElement registerButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    public String getTitle() {
        logger.info("Page title retrieved: {}", pageTitle.getAttribute("alt"));
        return pageTitle.getAttribute("alt");

    }

    public Boolean isNewsLetterFieldDisplayed() {
        logger.info("Newsletter field displayed: {}", newsLetterField.isDisplayed());
        return newsLetterField.isDisplayed();
    }

    public void loginButtonClick() {
        if (loginButton.isDisplayed()) {
            loginButton.click();
            logger.info("Login button clicked");
        }
    }

    public Boolean isLogoutButtonDisplayed() {
        logger.info("Logout button displayed: {}", logOutButton.isDisplayed());
        return logOutButton.isDisplayed();
    }

    public void clickLogOutButton() {
        logOutButton.click();
        logger.info("Logout button clicked");
    }

    public void sendKeyToSearchField(String keyword) {
        searchInputField.sendKeys(keyword);
        logger.info("Entered '{}' in search field", keyword);
    }

    public void clickSearchButton() {
        searchButton.click();
        logger.info("Search button clicked");
    }

    public void clickRegisterButton() {
        registerButton.click();
        logger.info("Register button clicked");
    }

}
