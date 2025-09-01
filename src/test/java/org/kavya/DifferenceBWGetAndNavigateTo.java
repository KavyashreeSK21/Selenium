package org.kavya;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DifferenceBWGetAndNavigateTo {

    @Test
    public void test()
    {
        WebDriver driver=new ChromeDriver();

        driver.get("http://www.google.com");
        System.out.println(driver.getTitle());

        driver.navigate().to("http://app.vwo.com");
        System.out.println(driver.getTitle());
        driver.navigate().refresh();
        driver.navigate().back();
        System.out.println(driver.getCurrentUrl());

        //both get and navigate.to method works same only difference is
        //by using get we cant move forward,backword and refresh
        //By using navigate.to() we can move forward, backword and refresh
        //get accept String as an argument
        //where as navigate.to() will accept both String and URL object as an argument




    }
}
