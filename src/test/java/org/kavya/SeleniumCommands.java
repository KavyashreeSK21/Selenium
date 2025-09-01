package org.kavya;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SeleniumCommands {

    @Test
    public void test()
    {
        //initialise the browser
        WebDriver driver=new ChromeDriver();


        //Navigate to the url
        driver.get("http://www.google.com");

        //get title
        System.out.println(driver.getTitle());

        //get current url
        System.out.println(driver.getCurrentUrl());

        //get page source- i.e html source code
        System.out.println(driver.getPageSource());
    }
}
