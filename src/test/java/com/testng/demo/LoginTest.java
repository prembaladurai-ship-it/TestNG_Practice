package com.testng.demo;
import com.testng.pages.LoginPage;


import org.testng.annotations.*;

public class LoginTest extends BaseTest {
 
    LoginPage loginPage;


    @Test
    public void testLogin() {
        
        driver.get("https://demowebshop.tricentis.com/login");
        loginPage = new LoginPage(driver);
        loginPage.enterEmail("your_registered_email@example.com");
        loginPage.enterPassword("your_password");
        loginPage.clickLogin();
        // Add assertions here to verify login success
    }

}