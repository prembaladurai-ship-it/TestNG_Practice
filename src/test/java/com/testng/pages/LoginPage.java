package com.testng.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



public class LoginPage{
    private WebDriver driver;

    // Locators from Demo Web Shop
    private By emailField = By.id("Email");
    private By passwordField = By.id("Password");
    private By loginButton = By.cssSelector("input.button-1.login-button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public String getEmailValue() {
        return driver.findElement(emailField).getAttribute("value");
    }
    
    public String getPasswordValue() {
        return driver.findElement(passwordField).getAttribute("value");
    }
    
    public boolean isLoginSuccessful() {
        // Example: check if "Log out" link is visible after login
        return driver.findElements(By.linkText("Log out")).size() > 0;
    }
}