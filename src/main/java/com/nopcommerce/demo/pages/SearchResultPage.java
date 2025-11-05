package com.nopcommerce.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class SearchResultPage {
    private WebDriver driver;
    @FindBy(xpath = "//input[@id='q']")
    private WebElement searchedKeyword;
    @FindBy(xpath="//div[@class='item-grid']")
    private List<WebElement> products ;
    @FindBy(xpath = "//h2[@class='product-title']")
    private WebElement productNames;
    @FindBy(xpath = "//div[@class='no-result']")
    private WebElement validationMessage;

    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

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
}
