package com.testng.pages;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class SearchPage {
    private WebDriver driver;

    // Locators from Demo Web Shop
    private By searchBox = By.id("small-searchterms");
    private By searchButton = By.cssSelector("input.button-1.search-box-button");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterSearchTerm(String term) {
        driver.findElement(searchBox).sendKeys(term);
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }

    public String getSearchBoxValue() {
        return driver.findElement(searchBox).getAttribute("value");
    }

    public boolean isSearchResultDisplayed() {
            return driver.findElements(By.cssSelector(".product-item")).size() > 0;
        }

    public boolean isSearchResultRelevant(String term) {
        List<WebElement> results = driver.findElements(By.cssSelector(".product-item .product-title"));
        for (WebElement result : results) {
            if (result.getText().toLowerCase().contains(term.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
}