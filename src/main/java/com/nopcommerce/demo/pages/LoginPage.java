package com.nopcommerce.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;
    @FindBy(xpath = "//input[@id='Email']")
    private WebElement emailInputField;
    @FindBy(xpath = "//input[@id='Password']")
    private WebElement passwordField;
    @FindBy(xpath ="//button[text()='Log in']")
    private  WebElement loginButton;
    @FindBy(xpath = "//div[@class ='message-error validation-summary-errors']")
    private WebElement loginErrorMessage;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    public void setEmailId(String emailaddress){
        emailInputField.sendKeys(emailaddress);
    }
    public void setPassword(String password){
        passwordField.sendKeys(password);
    }
    public void loginButtonClick(){
        loginButton.click();
    }
    public String getLoginErrorMessage(){
        return loginErrorMessage.getText();
    }




}
