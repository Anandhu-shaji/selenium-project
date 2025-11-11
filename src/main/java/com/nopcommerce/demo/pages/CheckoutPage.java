package com.nopcommerce.demo.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private WebDriver driver;
    private static final Logger logger = LogManager.getLogger(CheckoutPage.class);
    private WebDriverWait wait;
    private Select select;
    @FindBy(xpath = "//input[@id='BillingNewAddress_FirstName']")
    private WebElement firstNameInput;
    @FindBy(xpath = "//input[@id='BillingNewAddress_LastName']")
    private WebElement lastNameInput;
    @FindBy(xpath = "//input[@id='BillingNewAddress_Email']")
    private WebElement emailInput;
    @FindBy(id = "BillingNewAddress_CountryId")
    private WebElement countryDropdown;
    @FindBy(id = "BillingNewAddress_StateProvinceId")
    private WebElement stateDropdown;
    @FindBy(xpath = "//input[@id='BillingNewAddress_City']")
    private WebElement cityInput;
    @FindBy(xpath = "//input[@id='BillingNewAddress_Address1']")
    private WebElement firstAddressInput;
    @FindBy(xpath = "//input[@id='BillingNewAddress_Address2']")
    private WebElement secondAddressInput;
    @FindBy(xpath = "//input[@id='BillingNewAddress_ZipPostalCode']")
    private WebElement zipCodeInput;
    @FindBy(xpath = "//input[@id='BillingNewAddress_PhoneNumber']")
    private WebElement phoneNumberInput;
    @FindBy(xpath = "//button[text()='Save']/following-sibling::button")
    private WebElement continueBtnInBilling;
    @FindBy(xpath = "//div[@id='checkout-step-shipping-method']")
    private WebElement shippingMethodSection;
    @FindBy(xpath = "//input[@id='shippingoption_1']")
    private WebElement oneDayAirShippingMethod;
    @FindBy(xpath = "//button[@class='button-1 shipping-method-next-step-button']")
    private WebElement continueBtnInShippingMethod;
    @FindBy(xpath = "//div[@id='checkout-step-payment-method']")
    private WebElement paymentMethodSection;
    @FindBy(xpath = "//input[@id='paymentmethod_1']")
    private WebElement creditCardBtn;
    @FindBy(xpath = "//div[@id='payment-method-buttons-container']//child::button")
    private WebElement continueBtnInPaymentMethod;
    @FindBy(xpath = "//div[@id='payment-info-buttons-container']//button[contains(@class,'button-1 payment-info-next-step-button')]")
    private WebElement continueBtnInPaymentInfo;
    @FindBy(xpath = "//div[@id='confirm-order-buttons-container']//child::button")
    private WebElement confirmBtn;
    @FindBy(xpath = " //div[@class='section order-completed']")
    private WebElement orderCompleteSection;
    @FindBy(xpath = "//div[@class='details-link']")
    private WebElement orderDetails;


    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }


    public void setFirstname(String firstName) {
        logger.info("Entering firstName : {}", firstName);
        firstNameInput.sendKeys(firstName);
    }

    public void setLastname(String lastName) {
        logger.info("Entering Last Name : {}", lastName);
        lastNameInput.sendKeys(lastName);
    }


    public void setEmail(String email) {
        logger.info("Entering email : {}", email);
        emailInput.sendKeys(email);
    }

    public void selectDropdown(String text, String key) {

        switch (key) {
            case "country":
                logger.info("Choosing country : {}", text);
                select = new Select(countryDropdown);
                select.selectByVisibleText(text);
                break;

            case "state":
                logger.info("Choosing state : {}", text);
                select = new Select(stateDropdown);
                select.selectByVisibleText(text);
                break;
            default:
                break;

        }


    }

    public void setAddress(String address) {
        logger.info("Entering first address {}", address);
        firstAddressInput.sendKeys(address);
        logger.info("Entering second address {} ", address);
        secondAddressInput.sendKeys(address);

    }

    public void setZipCode(String zipCode) {
        logger.info("Entering zip code {} ", zipCode);
        zipCodeInput.sendKeys(zipCode);
    }

    public void setPhoneNumber(String phoneNumber) {
        logger.info("Entering phone number {} ", phoneNumber);
        phoneNumberInput.sendKeys(phoneNumber);
    }

    public void setCity(String city) {
        logger.info("Entering city {} ", city);
        cityInput.sendKeys(city);
    }

    public void chooseShippingMethod() {
        logger.info("Choosing Shipping method : ");
        oneDayAirShippingMethod.click();
    }

    public void clickConfirmBtn() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='checkout-step-confirm-order']")));
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(confirmBtn));
        button.click();
        logger.info("Confirm button clicked");


    }

    public Boolean isSuccessMessageContains(String message) {
        logger.info("Success message displayed : {}", orderCompleteSection.getText().contains(message));
        return orderCompleteSection.getText().contains(message);
    }

    public void clickContinueBtnInShippingAddress() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtnInBilling));
        continueBtnInBilling.click();
        logger.info("Billing : continue button clicked");
    }

    public void clickContinueBtnInPaymentInfo() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtnInPaymentInfo));
        continueBtnInPaymentInfo.click();
        logger.info("Payment info : continue button clicked");
    }

    public void clickContinueBtnInPaymentMethod() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtnInPaymentMethod));
        continueBtnInPaymentMethod.click();
        logger.info("Payment method : continue button clicked");
    }

    public void clickContinueBtnInShippingMethod() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtnInShippingMethod));
        continueBtnInShippingMethod.click();
        logger.info("Shipping method : continue button clicked");
    }
}
