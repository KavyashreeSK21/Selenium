package org.kavya;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MiniProject2 {

    @Test
    public void textMessage() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://app.vwo.com/#/login");

        WebElement emailId=driver.findElement(By.id("login-username"));
        emailId.sendKeys("admin@admin.com");

        WebElement password=driver.findElement(By.name("password"));
        password.sendKeys("12345");

        WebElement submitBtn=driver.findElement(By.id("js-login-btn"));
        submitBtn.click();

        Thread.sleep(3000);

        String errorMsg=driver.findElement(By.id("js-notification-box-msg")).getText();
        Assert.assertEquals(errorMsg,"Your email, password, IP address or location did not match");

        driver.quit();


    }
}
