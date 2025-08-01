package com.sdet.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class SauceDemoPurchaseTest {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Starting E-commerce Purchase Automation Test ---");

        // 1. Setup WebDriver using WebDriverManager
        // This line automatically downloads and configures the ChromeDriver
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        // This is an explicit wait, a best practice for waiting for elements to appear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // 2. Navigate to the Login Page
            driver.get("https://www.saucedemo.com/");
            System.out.println("Navigated to the login page.");
            driver.manage().window().maximize();

            // 3. Perform Login
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click(); // <-- This line is now correct
            System.out.println("Login successful.");

            // 4. Verify Landing on Product Page
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));
            System.out.println("Landed on the products page.");

            // 5. Add a Product to the Cart
            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
            System.out.println("Added 'Sauce Labs Backpack' to the cart.");

            // 6. Go to the Shopping Cart
            driver.findElement(By.className("shopping_cart_link")).click();
            System.out.println("Navigated to the shopping cart.");

            // 7. Assert that the item is in the cart
            String cartItemName = driver.findElement(By.className("inventory_item_name")).getText();
            if (cartItemName.equals("Sauce Labs Backpack")) {
                System.out.println("Assertion Passed: Item 'Sauce Labs Backpack' is in the cart.");
            } else {
                System.out.println("Assertion Failed: Item 'Sauce Labs Backpack' is NOT in the cart.");
            }

            // 8. Proceed to Checkout
            driver.findElement(By.id("checkout")).click();
            System.out.println("Proceeded to checkout.");

            // 9. Fill out Checkout Information
            driver.findElement(By.id("first-name")).sendKeys("Tester");
            driver.findElement(By.id("last-name")).sendKeys("Automator");
            driver.findElement(By.id("postal-code")).sendKeys("12345");
            driver.findElement(By.id("continue")).click();
            System.out.println("Filled out checkout information.");

            // 10. Final Checkout Page
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("summary_info")));
            driver.findElement(By.id("finish")).click();
            System.out.println("Clicked on 'Finish'.");

            // 11. Final Assertion (Verify Purchase Success Message)
            // This wait is added to ensure the element is visible before we check its text
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("complete-header")));
            String thankYouMessage = driver.findElement(By.className("complete-header")).getText();

            // This is the updated assertion to match the actual message from the website
            if (thankYouMessage.equals("Thank you for your order!")) {
                System.out.println("Assertion Passed: Purchase completed successfully.");
            } else {
                System.out.println("Assertion Failed: Purchase completion message not found.");
                System.out.println("Actual message was: " + thankYouMessage);
            }

        } catch (Exception e) {
            System.err.println("An error occurred during the test: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // 12. Clean Up: Close the browser
            Thread.sleep(3000); // Wait for a few seconds to see the result
            driver.quit();
            System.out.println("Browser closed. Test finished.");
        }
    }
}