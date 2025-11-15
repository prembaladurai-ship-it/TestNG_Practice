


package com.testng.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



public class RegistrationPage {
    private WebDriver driver;

    // Locators from Demo Web Shop
    private By genderMaleRadio = By.id("gender-male");
    private By genderFemaleRadio = By.id("gender-female");
    private By firstNameField = By.id("FirstName");
    private By lastNameField = By.id("LastName");
    private By emailField = By.id("Email");
    private By passwordField = By.id("Password");
    private By confirmPasswordField = By.id("ConfirmPassword");
    private By registerButton = By.id("register-button");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("male")) {
            driver.findElement(genderMaleRadio).click();
        } else {
            driver.findElement(genderFemaleRadio).click();
        }
    }

    public void enterFirstName(String firstName) {
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void confirmPassword(String password) {
        driver.findElement(confirmPasswordField).sendKeys(password);
    }

    public void clickRegister() {
        driver.findElement(registerButton).click();
    }
    public String getFirstNameValue() {
        return driver.findElement(firstNameField).getAttribute("value");
    }
    
    public String getLastNameValue() {
        return driver.findElement(lastNameField).getAttribute("value");
    }
    
    public String getEmailValue() {
        return driver.findElement(emailField).getAttribute("value");
    }
    
    public String getConfirmPasswordValue() {
        return driver.findElement(confirmPasswordField).getAttribute("value");
    }
    
    public boolean isRegistrationSuccessful() {
        return driver.findElement(By.className("result")).getText().contains("Your registration completed");
    }

    
}


