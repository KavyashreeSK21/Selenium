package org.kavya;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MiniProject1 {

    @Test
    public void verifyText_Katalon()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://katalon-demo-cura.herokuapp.com/");

        Assert.assertEquals(driver.getTitle(),"CURA Healthcare Service");
        Assert.assertEquals(driver.getCurrentUrl(),"https://katalon-demo-cura.herokuapp.com/");
        if(driver.getPageSource().contains("CURA Healthcare Service"))
        {
            System.out.println("Testcase passed");
            Assert.assertTrue(true);
        }
        else
        {
            System.out.println("Test Failed");
            Assert.fail();
        }

        driver.quit();
    }


}
