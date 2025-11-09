package com.nopcommerce.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
    private WebDriver driver;
    @FindBy(xpath = "//img[@alt='nopCommerce demo store']")
    private WebElement pageTitle;
    @FindBy(xpath = "//div[@class='newsletter-email']")
    private WebElement newsLetterField;
    @FindBy(xpath = "//a[text() = 'Log in']")
    private WebElement loginButton;
    @FindBy(xpath = "//a[text()='Log out']")
    private WebElement logOutButton;
    @FindBy(xpath="//input[@id='small-searchterms']")
    private WebElement searchInputField;
    @FindBy(xpath="//button[@class='button-1 search-box-button' and text()='Search']")
    private WebElement searchButton;
    @FindBy(xpath = "//a[@class='ico-register']")
    private WebElement registerButton;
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

    public void getortedPLP(){

    }

}
