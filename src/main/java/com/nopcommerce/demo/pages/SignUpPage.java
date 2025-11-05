package com.nopcommerce.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.awt.*;

public class SignUpPage {
    private WebDriver driver;
    @FindBy(xpath = "//input[@id='gender-male']")
    private  WebElement maleGenderRadioButton;
    @FindBy(xpath = "//input[@id='gender-female']")
    private  WebElement femaleGenderRadioButton;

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

    @FindBy(xpath ="//button[@id='register-button']")
    private  WebElement registerButton;

    @FindBy(xpath ="//div[@class='result']")
    private WebElement result;

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }


    public  void clickGender(String gender) {
        if (gender.equalsIgnoreCase("male"))
            maleGenderRadioButton.click();
        else
            femaleGenderRadioButton.click();
    }

    public void sendFirstName(String firstName) {
        firstNameInput.sendKeys(firstName);

    }
    public void sendLastName(String lastName) {
        lastNameInput.sendKeys(lastName);

    }
    public void sendEmail(String email) {
        emailInput.sendKeys(email);

    }
    public void sendPassword(String password) {
        passwordInput.sendKeys(password);

    }
    public void sendConfirmPassword(String password) {
        confirmPasswordInput.sendKeys(password);

    }

    public void registerButtonClick() {
        registerButton.click();
    }

    public String getSuccessMessage() {

        return result.getText();
    }
}
