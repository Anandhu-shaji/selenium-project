package com.nopcommerce.demo.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.apache.poi.sl.draw.geom.GuideIf.Op.min;

public class SearchResultPage {
    private WebDriver driver;
    private WebDriverWait wait;
    @FindBy(xpath = "//input[@id='q']")
    private WebElement searchedKeyword;
    @FindBy(xpath="//div[@class='item-grid']")
    private List<WebElement> products ;
    @FindBy(xpath = "//h2[@class='product-title']")
    private WebElement productName;
    @FindBy(xpath = "//div[@class='no-result']")
    private WebElement validationMessage;
    @FindBy(xpath = "//button[@class='button-2 product-box-add-to-cart-button']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//div[contains(@class,'bar-notification')]//p[@class='content']")
    private WebElement notificationMessage;

    @FindBy(xpath = "//li[@id='topcartlink']")
    private  WebElement shoppingCartBtn;

    @FindBy(xpath="//span[@class='ui-slider-handle ui-corner-all ui-state-default'][1]")
    private WebElement minSlideBar;
    @FindBy(xpath="//span[@class='ui-slider-handle ui-corner-all ui-state-default'][2]")
    private WebElement maxSlideBar;

    @FindBy(xpath="//div[@class='selected-price-range']/span[1]")
    private WebElement selectedMinValue;
    @FindBy(xpath="//div[@class='selected-price-range']/span[2]")
    private WebElement selectedMaxValue;

    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));

    }


    public String getSearchedKeyword() {
        return searchedKeyword.getAttribute("value");
    }
    public List<String> getProductNames(){
        List<String> productNames = new ArrayList<>();

        for (WebElement product : products) {
            productNames.add(product.getText());
        }

        return productNames;
    }
    public String getValidationMessage(){

        return validationMessage.getText();
    }

    public void clickAddtoCartButton() {
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//article[@class='product-item']")));
            addToCartButton.click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'bar-notification')]//p[@class='content']")));

        } catch (TimeoutException e) {
            addToCartButton.click();
        }


    }
    public String getProductName(){
        try {
            return productName.getText();
        }catch (StaleElementReferenceException e){
            return productName.getText();
        }

    }
    public String getNotificationMessage(){
        String popUpMessage = null;
        try{
            WebElement successMessage = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'bar-notification')]//p[@class='content']")));
            return notificationMessage.getText();
        }catch (TimeoutException e){
            addToCartButton.click();
            notificationMessage.getText();
            return notificationMessage.getText();
        }


    }


    public void clickTopShoppingCartBtn() {
        // Wait for the bar-notification to disappear
                wait.until(ExpectedConditions.invisibilityOf(notificationMessage));
                shoppingCartBtn.click();
    }
    public void moveSlider( double targetedMinPrice,double targetedMaxPrice){
        Actions actions=new Actions(driver);
        double currentMinPrice = Double.parseDouble(selectedMinValue.getText());
        double currentMaxPrice = Double.parseDouble(selectedMaxValue.getText());

        while((currentMinPrice<=targetedMinPrice) && (currentMaxPrice<=targetedMaxPrice)){
            actions.dragAndDropBy(minSlideBar,20,0).perform();
            currentMinPrice = Double.parseDouble(selectedMinValue.getText());
            actions.dragAndDropBy(maxSlideBar,0,30).perform();
            currentMaxPrice = Double.parseDouble(selectedMaxValue.getText());
        }





    }
    public String getSelectedMin(){
        return selectedMinValue.getText();
    }
    public String getSelectedMax(){
        return selectedMaxValue.getText();
    }


}
