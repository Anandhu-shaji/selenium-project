package com.nopcommerce.demo.pages;

import org.apache.commons.math3.analysis.function.Exp;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SearchResultPage {
    private static final Logger logger = LogManager.getLogger(SearchResultPage.class);
    private WebDriver driver;
    private WebDriverWait wait;
    @FindBy(xpath = "//input[@id='q']")
    private WebElement searchedKeyword;
    @FindBy(xpath = "//div[@class='item-grid']")
    private List<WebElement> products;
    @FindBy(xpath = "//h2[@class='product-title']")
    private WebElement productName;
    @FindBy(xpath = "//div[@class='no-result']")
    private WebElement validationMessage;
    @FindBy(xpath = "//button[@class='button-2 product-box-add-to-cart-button']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//div[contains(@class,'bar-notification')]//p[@class='content']")
    private WebElement notificationMessage;

    @FindBy(xpath = "//li[@id='topcartlink']")
    private WebElement shoppingCartBtn;

    @FindBy(xpath = "//div[@id='price-range-slider']//span[contains(@class, 'ui-slider-handle')]")
    private List<WebElement> handles;

    @FindBy(xpath = "//span[@class='from']")
    private WebElement min;
    @FindBy(xpath = "//span[@class='to']")
    private WebElement max;
    @FindBy(xpath = "//li[@class='inactive']/a[text()=' Books ']")
    private WebElement bookCateogery;
    @FindBy(xpath = "//div[@class='page-title']")
    private WebElement pageTitle;
    @FindBy(id = "products-orderby")
    private WebElement dropDown;
    @FindBy(xpath = "//span[@class='price actual-price']")
    private List<WebElement> priceElements;

    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    }


    public String getSearchedKeyword() {
        logger.info("Fetching searched keyword text");
        return searchedKeyword.getAttribute("value");
    }

    public List<String> getProductNames() {
        logger.info("Fetching all product names");
        List<String> productNames = new ArrayList<>();

        for (WebElement product : products) {
            productNames.add(product.getText());
        }

        return productNames;
    }

    public String getValidationMessage() {
        logger.info("Fetching validation message");
        return validationMessage.getText();
    }

    public void clickAddToCartButton() {
        logger.info("Clicking add to cart button");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//article[@class='product-item']")));
            addToCartButton.click();
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'bar-notification')]//p[@class='content']")));

        } catch (TimeoutException e) {
            addToCartButton.click();
        }


    }

    public String getProductName() {
        logger.info("Fetching product name");
        try {
            return productName.getText();
        } catch (StaleElementReferenceException e) {
            return productName.getText();
        }

    }

    public String getNotificationMessage() {
        logger.info("Fetching notification popup message");
        String popUpMessage = null;
        try {
            WebElement successMessage = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'bar-notification')]//p[@class='content']")));
            return notificationMessage.getText();
        } catch (TimeoutException e) {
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

    public void moveSlider(double targetMin, double targetMax) {
        Actions actions = new Actions(driver);
        wait.until(ExpectedConditions.visibilityOf(min));
        wait.until(ExpectedConditions.visibilityOf(max));


        while (true) {
            if (getSelectedMin() >= targetMin && getSelectedMax() <= targetMax) {
                break;
            }
            if (getSelectedMin() < targetMin) {

                wait.until(ExpectedConditions.visibilityOf(handles.getFirst()));
                actions.clickAndHold(handles.getFirst()).moveByOffset(20, 0).release().perform();
            }
            if (getSelectedMax() > targetMax) {
                wait.until(ExpectedConditions.visibilityOf(handles.get(1)));
                actions.clickAndHold(handles.get(1)).moveByOffset(0, 80).release().perform();
            }
        }


    }

    public double getSelectedMin() {
        return Double.parseDouble(min.getText());
    }

    public double getSelectedMax() {
        return Double.parseDouble(max.getText());
    }

    public void clickCategory() {
        bookCateogery.click();
    }

    public String getPageTitle() {
        wait.until(ExpectedConditions.visibilityOf(pageTitle));
        return pageTitle.getText();
    }

    public void selectDropDown(String options) {
        Select select = new Select(dropDown);
        select.selectByVisibleText(options);
        try {
            wait.until(ExpectedConditions.attributeContains(By.cssSelector(".ajax-products-busy"), "style", "display: block"));
        } catch (TimeoutException e) {
            select.selectByVisibleText(options);
        }

    }

    public boolean sortedPLP() {
        By loader = By.cssSelector(".ajax-products-busy");
        try {
            wait.until(ExpectedConditions.attributeContains(loader, "style", "display: none"));
            logger.info("AJAX loader disappeared.");
        } catch (TimeoutException e) {
            logger.info("Timeout waiting for AJAX loader to disappear.");

        }

        List<Double> prices = new ArrayList<>();
        boolean isSorted = true;
        for (WebElement el : priceElements) {
            String priceText = el.getText().replace("$", "").replace(",", "").trim();
            if (!priceText.isEmpty()) {
                prices.add(Double.parseDouble(priceText));
            }
        }
        for (int i = 0; i < prices.size() - 1; i++) {
            if (prices.get(i) > prices.get(i + 1)) {
                isSorted = false;
                break;
            }

        }
        return isSorted;

    }


}
