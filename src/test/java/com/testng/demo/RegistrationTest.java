package com.testng.demo;

import com.testng.pages.RegistrationPage;


import org.testng.annotations.*;

public class RegistrationTest extends BaseTest {
 
    RegistrationPage registrationPage;


    @Test
    public void testUserRegistration() {
        driver.get("https://demowebshop.tricentis.com/register");
        registrationPage = new RegistrationPage(driver);
        registrationPage.selectGender("female");
        registrationPage.enterFirstName("Jane");
        registrationPage.enterLastName("Doe");
        registrationPage.enterEmail("janedoe" + System.currentTimeMillis() + "@example.com");
        registrationPage.enterPassword("Password123");
        registrationPage.confirmPassword("Password123");
        registrationPage.clickRegister();
        // Add assertions here to verify success message
    }

}