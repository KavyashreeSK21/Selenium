package org.kavya;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class OptionsClassInSelenium {

    @Test
    public void test()
    {
        //for all the browsers we are having an option class
        //Before launching the browser, we are giving some instructions to the browser
        //By using ChromeOptions, we can run in Headless mood, Incognito mood, We can maximise or minimize the window

        ChromeOptions options = new ChromeOptions();
       // options.addArguments("--headless");
      //  options.addArguments("--incognito");
        options.addArguments("--window-size=800,600");

        WebDriver driver=new ChromeDriver(options);
        driver.get("http://www.google.com");
        System.out.println(driver.getTitle());


        driver.quit();

    }
}
