package com.nopcommerce.demo.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.awt.*;

public class SignUpPage {
    private WebDriver driver;
    private static final Logger logger = LogManager.getLogger(SignUpPage.class);
    @FindBy(xpath = "//input[@id='gender-male']")
    private WebElement maleGenderRadioButton;
    @FindBy(xpath = "//input[@id='gender-female']")
    private WebElement femaleGenderRadioButton;

    @FindBy(xpath = "//input[@id='FirstName']")
    private WebElement firstNameInput;
    @FindBy(xpath = "//input[@id='LastName']")
    private WebElement lastNameInput;

    @FindBy(xpath = "//input[@id='Email']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@id='Password']")
    private WebElement passwordInput;
    @FindBy(xpath = "//input[@id='ConfirmPassword']")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//button[@id='register-button']")
    private WebElement registerButton;

    @FindBy(xpath = "//div[@class='result']")
    private WebElement result;

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }


    public void clickGender(String gender) {
        logger.info("Clicking {} gender option  ", gender);
        if (gender.equalsIgnoreCase("male"))
            maleGenderRadioButton.click();
        else
            femaleGenderRadioButton.click();
    }

    public void sendFirstName(String firstName) {
        logger.info("Entering firstName : {}", firstName);
        firstNameInput.sendKeys(firstName);

    }

    public void sendLastName(String lastName) {
        logger.info("Entering Last Name : {}", lastName);
        lastNameInput.sendKeys(lastName);

    }

    public void sendEmail(String email) {
        logger.info("Entering email : {}", email);
        emailInput.sendKeys(email);

    }

    public void sendPassword(String password) {
        logger.info("Entering password : ");
        passwordInput.sendKeys(password);

    }

    public void sendConfirmPassword(String password) {
        logger.info("Confirming password : ");
        confirmPasswordInput.sendKeys(password);

    }

    public void registerButtonClick() {
        logger.info("Clicking Register button");
        registerButton.click();
    }

    public String getSuccessMessage() {
        logger.info("Fetching Success message after registering");
        return result.getText();
    }
}
