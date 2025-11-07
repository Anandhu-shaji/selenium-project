package com.nopcommerce.demo.pages;

import org.apache.commons.math3.analysis.function.Exp;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private  Select select ;
    @FindBy(xpath = "//input[@id='BillingNewAddress_FirstName']")
    private WebElement firstNameInput;
    @FindBy(xpath = "//input[@id='BillingNewAddress_LastName']")
    private WebElement lastNameInput;
    @FindBy(xpath = "//input[@id='BillingNewAddress_Email']")
    private WebElement emailInput;
    @FindBy(id="BillingNewAddress_CountryId")
    private WebElement countryDropdown;
    @FindBy(id="BillingNewAddress_StateProvinceId")
    private WebElement stateDropdown;
    @FindBy(xpath = "//input[@id='BillingNewAddress_City']")
    private WebElement cityInput;
    @FindBy(xpath = "//input[@id='BillingNewAddress_Address1']")
    private WebElement firstAddressInput;
    @FindBy(xpath = "//input[@id='BillingNewAddress_Address2']")
    private WebElement secondAddressInput;
    @FindBy(xpath="//input[@id='BillingNewAddress_ZipPostalCode']")
    private WebElement zipCodeInput;
    @FindBy(xpath="//input[@id='BillingNewAddress_PhoneNumber']")
    private WebElement phoneNumberInput;
    @FindBy(xpath="//button[text()='Save']/following-sibling::button")
    private WebElement continueBtnInBilling;
    @FindBy(xpath="//div[@id='checkout-step-shipping-method']")
    private WebElement shippingMethodSection;
    @FindBy(xpath="//input[@id='shippingoption_1']")
    private WebElement oneDayAirShippingMethod;
    @FindBy(xpath="//button[@class='button-1 shipping-method-next-step-button']")
    private WebElement continueBtnInShippingMethod;
    @FindBy(xpath="//div[@id='checkout-step-payment-method']")
    private WebElement paymentMethodSection;
    @FindBy(xpath = "//input[@id='paymentmethod_1']")
    private WebElement creditCardBtn;
    @FindBy(xpath="//div[@id='payment-method-buttons-container']//child::button")
    private WebElement continueBtnInPaymentMethod;
    @FindBy(xpath="//div[@id='payment-info-buttons-container']//button[contains(@class,'button-1 payment-info-next-step-button')]")
    private WebElement continueBtnInPaymentInfo;
    @FindBy(xpath="//div[@id='confirm-order-buttons-container']//child::button")
    private WebElement confirmBtn;
    @FindBy(xpath=" //div[@class='section order-completed']")
    private WebElement orderCompleteSection;
    @FindBy(xpath = "//div[@class='details-link']")
    private WebElement orderDetails;






    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));

    }


    public void setFirstname(String firstName) {
        firstNameInput.sendKeys(firstName);
    }

    public void setLastname(String lastName) {
        lastNameInput.sendKeys(lastName);
    }


    public void setEmail(String email) {
        emailInput.sendKeys(email);
    }

    public void selectDropdown(String text , String key) {
        switch (key){
            case "country":
                select = new Select(countryDropdown);
                select.selectByVisibleText(text);
                break;

            case "state":
                select = new Select(stateDropdown);
                select.selectByVisibleText(text);
                break;
            default:
                break;

        }


    }

    public void setAddress(String address) {
        firstAddressInput.sendKeys(address);
        secondAddressInput.sendKeys(address);

    }

    public void setZipCode(String zipCode) {
        zipCodeInput.sendKeys(zipCode);
    }

    public void setPhoneNumber(String phoneNumber) {
        phoneNumberInput.sendKeys(phoneNumber);
    }

    public void setCity(String city) {
        cityInput.sendKeys(city);
    }

    public void chooseShippingMethod() {
        oneDayAirShippingMethod.click();
    }

    public void clickConfirmBtn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='checkout-step-confirm-order']")));
        WebElement  button= wait.until(ExpectedConditions.elementToBeClickable(confirmBtn));
        button.click();


    }

    public Boolean isSuccessMessageContains(String message) {
        return orderCompleteSection.getText().contains(message);
    }
    public void clickContinueBtnInShippingAddress(){
        wait.until(ExpectedConditions.elementToBeClickable(continueBtnInBilling));
        continueBtnInBilling.click();
    }
    public void clickContinueBtnInPaymentInfo(){
        wait.until(ExpectedConditions.elementToBeClickable(continueBtnInPaymentInfo));
        continueBtnInPaymentInfo.click();
    }
    public void clickContinueBtnInPaymentMethod(){
        wait.until(ExpectedConditions.elementToBeClickable(continueBtnInPaymentMethod));
        continueBtnInPaymentMethod.click();
    }
    public void clickContinueBtnInShippingMethod(){
        wait.until(ExpectedConditions.elementToBeClickable(continueBtnInShippingMethod));
        continueBtnInShippingMethod.click();
    }
}
