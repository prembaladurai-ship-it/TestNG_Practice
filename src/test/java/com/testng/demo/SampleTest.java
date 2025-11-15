package com.testng.demo;

import com.testng.Utils.DriverUtils;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import org.openqa.selenium.WebDriver;


public class SampleTest {
    
    WebDriver driver;

    @BeforeClass
    public void setup() {
        DriverUtils.createDriver("chrome");
        driver = DriverUtils.getDriver();
    }

    
    @Test
    public void openGoogle() {        
        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());  
    }

    @AfterClass
    public void teardown() {
        DriverUtils.quitDriver();
    }

}