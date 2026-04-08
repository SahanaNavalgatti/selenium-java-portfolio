package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;
//Contructor
   public LoginPage(WebDriver driver){
       this.driver = driver;
   }

   //Locators
    private By unserNameField = By.xpath("//input[@id='user-name']");
    private By passwordField = By.xpath("//input[@id='password']");
    private By loginClick= By.xpath("//input[@value='Login']");


    //Action Classes
    public void EnterUserName(String username){
        driver.findElement(unserNameField).sendKeys(username);
    }
    public void EnterPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }
    public void ClickLogin(){
        driver.findElement(loginClick).click();
    }
    public void Login(String Username,String Password){
       EnterUserName(Username);
        EnterPassword(Password);
        ClickLogin();


    }
}
