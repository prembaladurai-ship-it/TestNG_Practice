package com.testng.demo;
import com.testng.pages.LoginPage;
import com.testng.pages.RegistrationPage;
import com.testng.pages.SearchPage;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CombinedTest extends BaseTest {
    private RegistrationPage registrationPage;
    private LoginPage loginPage;
    private SearchPage searchPage;

    private String registeredEmail = "john.doe" + System.currentTimeMillis() + "@example.com";
    private String password = "Password123";

  



    @Test(priority = 1)
   

    public void testUserRegistration() {
        driver.get("https://demowebshop.tricentis.com/register");
        registrationPage = new RegistrationPage(driver);
        String firstName = "John";
        String lastName = "Doe";    
        


        registrationPage.selectGender("male");
        registrationPage.enterFirstName("John");
        registrationPage.enterLastName("Doe");
        registrationPage.enterEmail(registeredEmail);
        registrationPage.enterPassword(password);
        registrationPage.confirmPassword(password);
        //Assertions for regitration fields
        Assert.assertEquals(registrationPage.getFirstNameValue(), firstName, "First name mismatch");
        Assert.assertEquals(registrationPage.getLastNameValue(), lastName, "Last name mismatch");
        Assert.assertEquals(registrationPage.getEmailValue(), registeredEmail, "Email mismatch");
        Assert.assertEquals(registrationPage.getConfirmPasswordValue(), password, "Confirm password mismatch");


        registrationPage.clickRegister();
        //Assertion that registration is completed
        Assert.assertTrue(registrationPage.isRegistrationSuccessful(), "Registration failed or confirmation not visible");


    }

    @Test(priority = 2)
    @Parameters({"user_email", "user_password"})
    public void testUserLogin(String user_email, String user_password) {
        driver.get("https://demowebshop.tricentis.com/login");
        loginPage = new LoginPage(driver);
        loginPage.enterEmail(user_email);
        loginPage.enterPassword(user_password);

          // Assert entered values
          Assert.assertEquals(loginPage.getEmailValue(), registeredEmail, "Email input mismatch");
          Assert.assertEquals(loginPage.getPasswordValue(), password, "Password input mismatch");
  
  
        loginPage.clickLogin();


        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed or user not recognized");

    }

    @Test(invocationCount = 3, priority = 3, groups = {"search", "smoke"})
    public void testSearchFunctionality() {
        driver.get("https://demowebshop.tricentis.com");
        searchPage = new SearchPage(driver);
        String searchTerm = "computer";
        searchPage.enterSearchTerm("searchTerm");
        Assert.assertEquals(searchPage.getSearchBoxValue(), searchTerm, "Search term mismatch");


        searchPage.clickSearch();

        Assert.assertTrue(searchPage.isSearchResultDisplayed(), "Search results not displayed");
        Assert.assertTrue(searchPage.isSearchResultRelevant(searchTerm), "Search results may not be relevant");

    }
}