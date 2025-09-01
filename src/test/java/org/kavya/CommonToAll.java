package org.kavya;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CommonToAll {

    WebDriver driver;
    public void openBrowser(WebDriver driver,String url)
    {
        driver.get(url);
        driver.manage().window().maximize();
    }


    public void quitBrowser(WebDriver driver)
    {
        driver.quit();
    }

    public WebElement findElementByUsingPartialLinkText(WebDriver driver,String text)
    {
        return driver.findElement(By.partialLinkText(text));
    }
}
