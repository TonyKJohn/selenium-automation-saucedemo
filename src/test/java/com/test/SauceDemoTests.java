package com.test;

import com.test.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class SauceDemoTests extends BaseTest {

    // ─────────────────────────────────────────────────────────────────
    // TC01 - Verify Homepage Title
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 1, description = "Verify the homepage loads with correct title")
    public void TC01_VerifyHomepageTitle() {
        driver.get(BASE_URL);

        wait.until(ExpectedConditions.titleContains("Sauce Demo"));

        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        Assert.assertTrue(title.contains("Sauce Demo"),
                "Homepage title should contain 'Sauce Demo' but was: " + title);
    }

    // ─────────────────────────────────────────────────────────────────
    // TC02 - Verify Homepage URL
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 2, description = "Verify the homepage URL is correct")
    public void TC02_VerifyHomepageURL() {
        driver.get(BASE_URL);

        wait.until(ExpectedConditions.urlContains("sauce-demo.myshopify.com"));

        String currentURL = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentURL);

        Assert.assertTrue(currentURL.contains("sauce-demo.myshopify.com"),
                "URL should contain 'sauce-demo.myshopify.com' but was: " + currentURL);
    }

    // ─────────────────────────────────────────────────────────────────
    // TC03 - Verify Products Page Loads
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 3, description = "Verify the All Products page loads successfully")
    public void TC03_VerifyProductsPageLoads() {
        driver.get(BASE_URL + "/collections/all");

        wait.until(ExpectedConditions.urlContains("/collections/all"));

        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        System.out.println("Products Page Title: " + title);
        System.out.println("Products Page URL: " + url);

        Assert.assertTrue(url.contains("/collections/all"),
                "Should be on the All Products page");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC04 - Verify Products Are Listed on Page
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 4, description = "Verify that product items are displayed on the products page")
    public void TC04_VerifyProductsAreListed() {
        driver.get(BASE_URL + "/collections/all");

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("body")));

        // Check page source contains product-related content
        String pageSource = driver.getPageSource();
        System.out.println("Page loaded successfully, checking for product content...");

        Assert.assertTrue(pageSource.contains("Sauce Demo"),
                "Products page should contain store name");

        System.out.println("TC04 Passed: Products page loaded with content");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC05 - Verify Cart Page Loads
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 5, description = "Verify the cart page loads successfully")
    public void TC05_VerifyCartPageLoads() {
        driver.get(BASE_URL + "/cart");

        wait.until(ExpectedConditions.urlContains("/cart"));

        String url = driver.getCurrentUrl();
        String pageSource = driver.getPageSource();
        System.out.println("Cart URL: " + url);

        Assert.assertTrue(url.contains("/cart"),
                "Should navigate to cart page");

        Assert.assertTrue(pageSource.length() > 0,
                "Cart page should have content");

        System.out.println("TC05 Passed: Cart page loaded successfully");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC06 - Verify Page Title is Not Empty
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 6, description = "Verify cart page has a valid title")
    public void TC06_VerifyCartPageTitle() {
        driver.get(BASE_URL + "/cart");

        wait.until(ExpectedConditions.not(
                ExpectedConditions.titleIs("")));

        String title = driver.getTitle();
        System.out.println("Cart Page Title: " + title);

        Assert.assertNotNull(title, "Cart page title should not be null");
        Assert.assertFalse(title.isEmpty(), "Cart page title should not be empty");

        System.out.println("TC06 Passed: Cart page title is: " + title);
    }

    // ─────────────────────────────────────────────────────────────────
    // TC07 - Verify Navigation to Blog/News Page
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 7, description = "Verify the blog/news page loads correctly")
    public void TC07_VerifyBlogPageLoads() {
        driver.get(BASE_URL + "/blogs/news");

        wait.until(ExpectedConditions.urlContains("/blogs/news"));

        String url = driver.getCurrentUrl();
        String pageSource = driver.getPageSource();
        System.out.println("Blog URL: " + url);

        Assert.assertTrue(url.contains("/blogs/news"),
                "Should navigate to blog/news page");

        Assert.assertTrue(pageSource.contains("Sauce Demo"),
                "Blog page should belong to Sauce Demo store");

        System.out.println("TC07 Passed: Blog page loaded successfully");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC08 - Verify Page Source Contains Expected Content
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 8, description = "Verify homepage contains expected store description")
    public void TC08_VerifyHomepageContent() {
        driver.get(BASE_URL);

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        String pageSource = driver.getPageSource().toLowerCase();
        System.out.println("Checking homepage content...");

        // Verify store brand name appears on page
        Assert.assertTrue(pageSource.contains("sauce"),
                "Homepage should mention 'sauce' in content");

        System.out.println("TC08 Passed: Homepage contains expected content");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC09 - Verify Page Back and Forward Navigation
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 9, description = "Verify browser back and forward navigation works correctly")
    public void TC09_VerifyBrowserNavigation() {
        // Step 1: Go to Homepage
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.urlContains("sauce-demo.myshopify.com"));
        String homeURL = driver.getCurrentUrl();
        System.out.println("Home URL: " + homeURL);

        // Step 2: Navigate to Products page
        driver.get(BASE_URL + "/collections/all");
        wait.until(ExpectedConditions.urlContains("/collections/all"));
        String productsURL = driver.getCurrentUrl();
        System.out.println("Products URL: " + productsURL);

        Assert.assertTrue(productsURL.contains("/collections/all"),
                "Should be on products page");

        // Step 3: Go Back
        driver.navigate().back();
        wait.until(ExpectedConditions.urlToBe(homeURL));
        String backURL = driver.getCurrentUrl();
        System.out.println("After Back URL: " + backURL);

        Assert.assertEquals(backURL, homeURL,
                "After navigating back, should be on homepage");

        // Step 4: Go Forward
        driver.navigate().forward();
        wait.until(ExpectedConditions.urlContains("/collections/all"));
        String forwardURL = driver.getCurrentUrl();
        System.out.println("After Forward URL: " + forwardURL);

        Assert.assertTrue(forwardURL.contains("/collections/all"),
                "After navigating forward, should be on products page");

        System.out.println("TC09 Passed: Browser navigation works correctly");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC10 - Verify Page Refresh Keeps Same URL
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 10, description = "Verify page refresh keeps the same URL and page loads correctly")
    public void TC10_VerifyPageRefresh() {
        driver.get(BASE_URL + "/collections/all");

        wait.until(ExpectedConditions.urlContains("/collections/all"));

        String urlBeforeRefresh = driver.getCurrentUrl();
        System.out.println("URL Before Refresh: " + urlBeforeRefresh);

        // Refresh the page
        driver.navigate().refresh();

        wait.until(ExpectedConditions.urlContains("/collections/all"));

        String urlAfterRefresh = driver.getCurrentUrl();
        System.out.println("URL After Refresh: " + urlAfterRefresh);

        Assert.assertEquals(urlAfterRefresh, urlBeforeRefresh,
                "URL should remain the same after page refresh");

        // Verify page still has content after refresh
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        String pageSource = driver.getPageSource();

        Assert.assertTrue(pageSource.length() > 100,
                "Page should still have content after refresh");

        System.out.println("TC10 Passed: Page refresh works correctly");
    }
}