package org.kavya;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class SeleniumDemo {

    //selenium hierarchy
    //SearchContext(I)
    //WebDriver(I)
    //RemoteWebDriver(C)
    //ChromeDriver(C), FirefoxDriver(C),EdgeDriver(C)
    @Test
    public void test()
    {
        SearchContext driver = new ChromeDriver();

        WebDriver driver1= new ChromeDriver();

        RemoteWebDriver driver2=new ChromeDriver();

        ChromeDriver driver3 = new ChromeDriver();



        //we can do all this 3 ways but when we use which

        //use case 1 - we want to use only the Chrome browser the go with this

        ChromeDriver dri1 = new ChromeDriver();


        //use case 2- If we want to use Chrome now and later, I want to change it to edge the go for this

        WebDriver dri2= new ChromeDriver();
        dri2=new EdgeDriver();


        //use case 3- We want to run in multiple browsers and also in AWS then go with this

        RemoteWebDriver dri3=new ChromeDriver();
    }
}
