import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class FirstTest {

    WebDriver driver;
    private void login() {
        driver.get("https://www.saucedemo.com");
        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }

    @Test
    public void openGoogle() {
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);
        assert title.contains("Google");
    }

    @Test
    public void sauseDemo() {
       login();
        System.out.println("Page title is: " + driver.getTitle());
        assert driver.getTitle().contains("Swag Labs");
    }

    @Test
    public void cart(){
      login();
      WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2));
      WebElement addtoCart= wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']"))));
      addtoCart.click();
      WebElement goToCart= driver.findElement(By.xpath("//a[@class='shopping_cart_link']"));
      goToCart.click();
      assert driver.getCurrentUrl().contains("cart");

    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}