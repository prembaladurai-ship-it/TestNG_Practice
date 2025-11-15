package com.testng.demo;

import com.testng.pages.SearchPage;


import org.testng.annotations.*;

public class SearchTest extends BaseTest {

    SearchPage searchPage;


    @Test
    public void testSearchFunctionality() {
        driver.get("https://demowebshop.tricentis.com");
        searchPage = new SearchPage(driver);
        searchPage.enterSearchTerm("laptop");
        searchPage.clickSearch();
        // Add assertions here to verify search results
    }
}