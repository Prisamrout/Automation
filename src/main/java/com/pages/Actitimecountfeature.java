package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Actitimecountfeature {
    private WebDriver driver;
    private By featurecount=By.cssSelector("div#sideNavigationId span span");
    private WebDriverWait wait;

    Actitimecountfeature(WebDriver driver)
    {
        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public  String  gettileofFeaturepage()
    {
        return driver.getTitle();
    }
    public int getfeatureCount()
    {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(featurecount));
        return driver.findElements(featurecount).size()-1;
    }
    public List<String> getfeatureList()
    {
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(featurecount));
        } catch (Exception e) {
            System.out.println("Elements not found with selector: " + featurecount);
            System.out.println("Page Title: " + driver.getTitle());
            System.out.println("Page Source preview: " + driver.getPageSource().substring(0, Math.min(500, driver.getPageSource().length())));
            throw e;
        }
        List<String> arlst=new ArrayList<>();
        List<WebElement> lst=driver.findElements(featurecount);
        for(WebElement wb:lst)
        {
            String e=wb.getText();
            System.out.println(e);
            arlst.add(e);
        }
        return arlst;
    }

}
