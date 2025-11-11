package com.nopcommerce.demo.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage {
    private WebDriver driver;
    private static final Logger logger = LogManager.getLogger(ShoppingCartPage.class);
    @FindBy(xpath = "//a[@class='product-name']")
    private WebElement productName;
    @FindBy(xpath = "//div[@class='page-title']")
    private WebElement pageTitle;
    @FindBy(xpath = "//input[@id='termsofservice']")
    private WebElement termsOfServiceCheckbox;
    @FindBy(xpath = "//button[@id='checkout']")
    private WebElement checkoutBtn;

    public ShoppingCartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }


    public String getProductName() {
        logger.info("Fetching product name");
        return productName.getText();

    }

    public String getTitle() {
        logger.info("Fetching product title");
        return pageTitle.getText();
    }

    public void clickTermsOfService() {
        logger.info("Clicking terms of service");
        termsOfServiceCheckbox.click();
    }

    public void clickCheckoutBtn() {
        logger.info("Clicking checkout button");
        checkoutBtn.click();
    }
}
