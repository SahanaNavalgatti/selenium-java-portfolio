package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckOutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class SauceDemoTest extends BaseTest {


    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckOutPage checkoutPage;

    @BeforeMethod
    public void initPages() {

        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckOutPage(driver);
    }

    @Test
    public void successfulLogin() {
        driver.get("https://www.saucedemo.com");
        loginPage.Login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getTitle().contains("Swag"), "Login Failed");

    }
    @Test
    public void addToCart() {
        driver.get("https://www.saucedemo.com");
        loginPage.Login("standard_user", "secret_sauce");
        productsPage.addToCart();
        productsPage.goToCart();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"), "Cart page not loaded!");
    }
    @Test
    public void completePurchase() {
        driver.get("https://www.saucedemo.com");
        loginPage.Login("standard_user", "secret_sauce");
        productsPage.addToCart();
        productsPage.goToCart();
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutDetails("John", "Doe", "12345");
        checkoutPage.clickFinish();
        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!");
    }


}