package com.nopcommerce.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    private WebDriver driver;
    @FindBy(xpath = "//img[@alt='nopCommerce demo store']")
    public WebElement pageTitle;
    @FindBy(xpath = "//div[@class='newsletter-email']")
    public WebElement newsLetterField;
    @FindBy(xpath = "//a[text() = 'Log in']")
    public WebElement loginButton;
    @FindBy(xpath = "//a[text()='Log out']")
    public WebElement logOutButton;
    @FindBy(xpath="//input[@id='small-searchterms']")
    public WebElement searchInputField;
    @FindBy(xpath="//button[@class='button-1 search-box-button' and text()='Search']")
    public WebElement searchButton;
    @FindBy(xpath = "//a[@class='ico-register']")
    public WebElement registerButton;
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    public String getTitle() {
        return pageTitle.getAttribute("alt");

    }
    public Boolean isNewsLetterFieldDisplayed(){
        return newsLetterField.isDisplayed();
    }
    public void loginButtonClick()  {
        if (loginButton.isDisplayed()){
            loginButton.click();

        }
    }
    public Boolean isLogoutButtonDisplayed(){

        return logOutButton.isDisplayed();
    }

    public void clickLogOutButton() {
        logOutButton.click();
    }

    public void sendKeyToSearchField(String keyword) {
        searchInputField.sendKeys(keyword);
    }

    public void clickSearchButton() {
        searchButton.click();
    }

    public void clickRegisterButton() {

        registerButton.click();
    }
}
