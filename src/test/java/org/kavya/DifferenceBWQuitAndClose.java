package org.kavya;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DifferenceBWQuitAndClose {

    @Test
    public void test()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("http://app.vwo.com");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        driver.quit();

        //quit will close all the tabs and also it closes the window session, i.e session==null
        //close will close only the current window and it will not close the session i.e session!=null

        //quit will be used in the test suite as well as in the testcase
        //close will be used only at the test case level
    }
}
