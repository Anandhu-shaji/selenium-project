package com.nopcommerce.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage {
    private WebDriver driver;
    @FindBy(xpath = "//a[@class='product-name']")
    private  WebElement productName;
    @FindBy(xpath="//div[@class='page-title']")
    private WebElement pageTitle;
    @FindBy(xpath="//button[@class='button-2 continue-shopping-button']")
    private WebElement continueShoppingBtn;
    @FindBy(xpath = "//input[@id='termsofservice']")
    private WebElement termsOfServiceCheckbox;
    @FindBy(xpath = "//button[@id='checkout']")
    private WebElement checkoutBtn;

    public ShoppingCartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }


    public String getProductName() {
        return productName.getText();

    }
    public String getTitle(){
        return pageTitle.getText();
    }
    public void clickContinueShoppingBtn(){
        continueShoppingBtn.click();
    }


    public void clickTermsOfService() {
        termsOfServiceCheckbox.click();
    }
    public void clickCheckoutBtn() {
        checkoutBtn.click();
    }
}
