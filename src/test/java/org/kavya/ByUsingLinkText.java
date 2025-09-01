package org.kavya;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ByUsingLinkText extends CommonToAll{

    @Test
    public void byUsingPartialLinkText() throws InterruptedException {


        WebDriver driver=new ChromeDriver();
        openBrowser(driver,"https://app.vwo.com/#/login");
      //  driver.get("https://app.vwo.com/#/login");

        //By using Link text
       // driver.findElement(By.linkText("Start a free trial")).click();

        //by using partial link text
       //driver.findElement(By.partialLinkText("Start a free")).click();

        findElementByUsingPartialLinkText(driver,"Start a free").click();
        Assert.assertTrue(driver.getCurrentUrl().contains("free-trial"));

        Thread.sleep(3000);

        quitBrowser(driver);
    }
}
