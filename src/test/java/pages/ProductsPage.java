package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    private WebDriver driver;

    // Constructor
    public ProductsPage(WebDriver driver) {

        this.driver = driver;
    }

    // Locators
    private By addToCartButton = By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']");
    private By cartIcon = By.xpath("//a[@class='shopping_cart_link']");

    // Actions
    public void addToCart() {

        driver.findElement(addToCartButton).click();
    }

    public void goToCart() {
        driver.findElement(cartIcon).click();
    }
}