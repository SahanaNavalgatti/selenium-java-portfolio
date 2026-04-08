package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private WebDriver driver;

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By checkoutButton = By.xpath("//button[text()='Checkout']");

    // Actions
    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }
}