package com.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage {
    //Every class have its provate webDriver
    private WebDriver driver;
    //Locators
    private By Username=By.id("username");
    private By password=By.name("pwd");
    private By signbutton=By.id("loginButton");
    private By forgorpwdLink=By.linkText(("Forgot your password?"));
    //Constructor of page class
    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
    }
    // page actions
    public  String  getLoginPagetitle()
    {
       return driver.getTitle();
    }
    public boolean isForgotpasswordLinkExists()
    {
      return driver.findElement(forgorpwdLink).isDisplayed();
    }
    public void enterUserName(String Usrname)
    {
        driver.findElement(Username).sendKeys(Usrname);
    }
    public void enterpassword(String Password)
    {
        driver.findElement(password).sendKeys(Password);
    }
    public void clickloginbutton()
    {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(signbutton))
                .click();
    }
    public Actitimecountfeature doLogin(String un,String pw)
    {
        driver.findElement(Username).sendKeys(un);
        driver.findElement(password).sendKeys(pw);
        driver.findElement(signbutton).click();
        
        // Wait for page to fully load after login (wait for title to change or wait for navigation)
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(d -> !d.getTitle().contains("Login"));
        
        //page changing concept, return the actitime class object
       return new Actitimecountfeature(driver);
    }
}