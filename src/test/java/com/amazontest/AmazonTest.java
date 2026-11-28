package com.amazontest;




import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.amazon.in.AmazonHomePage;

public class AmazonTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();

            AmazonHomePage amazon =
                    new AmazonHomePage(driver);

            amazon.open();

            System.out.println(
                "Page Title: " + amazon.getPageTitle()
            );

        } finally {

            driver.quit();
        }
    }
}

	
