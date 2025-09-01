package org.kavya;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MiniProject3 extends CommonToAll{

    @Test
    public void verifyErrorMessageForFreeTrail() throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        openBrowser(driver,"https://app.vwo.com/#/login");

        driver.findElement(By.className("text-link")).click();

        Thread.sleep(3000);
        driver.findElement(By.name("email")).sendKeys("abc");
        driver.findElement(By.id("page-free-trial-step1-cu-gdpr-consent-checkbox")).click();

        Thread.sleep(2000);
        WebElement errorMsg=driver.findElement(By.className("invalid-reason"));

        System.out.println(errorMsg.getText());
       // Assert.assertEquals(errorMsg.getText(), "The email address you entered is incorrect.");

        quitBrowser(driver);
    }
}
